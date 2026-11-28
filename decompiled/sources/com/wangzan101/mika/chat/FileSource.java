package com.wangzan101.mika.chat;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLibrary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015JF\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/chat/FileSource;", "", TerminalActivity.EXTRA_CONVERSATION, "", "turnIndex", "", "runId", "atMs", "", "steerIndex", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)V", "getConversationId", "()Ljava/lang/String;", "getTurnIndex", "()I", "getRunId", "getAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSteerIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/wangzan101/mika/chat/FileSource;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileSource {
    public static final int $stable = 0;
    private final Long atMs;
    private final String conversationId;
    private final String runId;
    private final Integer steerIndex;
    private final int turnIndex;

    public static /* synthetic */ FileSource copy$default(FileSource fileSource, String str, int i, String str2, Long l, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fileSource.conversationId;
        }
        if ((i2 & 2) != 0) {
            i = fileSource.turnIndex;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = fileSource.runId;
        }
        String str3 = str2;
        if ((i2 & 8) != 0) {
            l = fileSource.atMs;
        }
        Long l2 = l;
        if ((i2 & 16) != 0) {
            num = fileSource.steerIndex;
        }
        return fileSource.copy(str, i3, str3, l2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTurnIndex() {
        return this.turnIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getSteerIndex() {
        return this.steerIndex;
    }

    public final FileSource copy(String conversationId, int turnIndex, String runId, Long atMs, Integer steerIndex) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new FileSource(conversationId, turnIndex, runId, atMs, steerIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileSource)) {
            return false;
        }
        FileSource fileSource = (FileSource) other;
        return Intrinsics.areEqual(this.conversationId, fileSource.conversationId) && this.turnIndex == fileSource.turnIndex && Intrinsics.areEqual(this.runId, fileSource.runId) && Intrinsics.areEqual(this.atMs, fileSource.atMs) && Intrinsics.areEqual(this.steerIndex, fileSource.steerIndex);
    }

    public int hashCode() {
        int iHashCode = ((this.conversationId.hashCode() * 31) + Integer.hashCode(this.turnIndex)) * 31;
        String str = this.runId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.atMs;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.steerIndex;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "FileSource(conversationId=" + this.conversationId + ", turnIndex=" + this.turnIndex + ", runId=" + this.runId + ", atMs=" + this.atMs + ", steerIndex=" + this.steerIndex + ")";
    }

    public FileSource(String conversationId, int i, String str, Long l, Integer num) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.conversationId = conversationId;
        this.turnIndex = i;
        this.runId = str;
        this.atMs = l;
        this.steerIndex = num;
    }

    public /* synthetic */ FileSource(String str, int i, String str2, Long l, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, l, (i2 & 16) != 0 ? null : num);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final int getTurnIndex() {
        return this.turnIndex;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final Long getAtMs() {
        return this.atMs;
    }

    public final Integer getSteerIndex() {
        return this.steerIndex;
    }
}
