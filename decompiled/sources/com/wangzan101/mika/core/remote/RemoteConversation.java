package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteCompanion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001a\u001a\u00020\tHÆ\u0003JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteConversation;", "", "id", "", TerminalActivity.EXTRA_TITLE, "updatedAtMs", "", "pinnedAtMs", "turnCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;I)V", "getId", "()Ljava/lang/String;", "getTitle", "getUpdatedAtMs", "()J", "getPinnedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTurnCount", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;I)Lcom/wangzan101/mika/core/remote/RemoteConversation;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteConversation {
    private final String id;
    private final Long pinnedAtMs;
    private final String title;
    private final int turnCount;
    private final long updatedAtMs;

    public static /* synthetic */ RemoteConversation copy$default(RemoteConversation remoteConversation, String str, String str2, long j, Long l, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = remoteConversation.id;
        }
        if ((i2 & 2) != 0) {
            str2 = remoteConversation.title;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            j = remoteConversation.updatedAtMs;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            l = remoteConversation.pinnedAtMs;
        }
        Long l2 = l;
        if ((i2 & 16) != 0) {
            i = remoteConversation.turnCount;
        }
        return remoteConversation.copy(str, str3, j2, l2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getUpdatedAtMs() {
        return this.updatedAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getPinnedAtMs() {
        return this.pinnedAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTurnCount() {
        return this.turnCount;
    }

    public final RemoteConversation copy(String id, String title, long updatedAtMs, Long pinnedAtMs, int turnCount) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new RemoteConversation(id, title, updatedAtMs, pinnedAtMs, turnCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteConversation)) {
            return false;
        }
        RemoteConversation remoteConversation = (RemoteConversation) other;
        return Intrinsics.areEqual(this.id, remoteConversation.id) && Intrinsics.areEqual(this.title, remoteConversation.title) && this.updatedAtMs == remoteConversation.updatedAtMs && Intrinsics.areEqual(this.pinnedAtMs, remoteConversation.pinnedAtMs) && this.turnCount == remoteConversation.turnCount;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.updatedAtMs)) * 31;
        Long l = this.pinnedAtMs;
        return ((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Integer.hashCode(this.turnCount);
    }

    public String toString() {
        return "RemoteConversation(id=" + this.id + ", title=" + this.title + ", updatedAtMs=" + this.updatedAtMs + ", pinnedAtMs=" + this.pinnedAtMs + ", turnCount=" + this.turnCount + ")";
    }

    public RemoteConversation(String id, String title, long j, Long l, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id;
        this.title = title;
        this.updatedAtMs = j;
        this.pinnedAtMs = l;
        this.turnCount = i;
    }

    public /* synthetic */ RemoteConversation(String str, String str2, long j, Long l, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, (i2 & 8) != 0 ? null : l, (i2 & 16) != 0 ? 0 : i);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUpdatedAtMs() {
        return this.updatedAtMs;
    }

    public final Long getPinnedAtMs() {
        return this.pinnedAtMs;
    }

    public final int getTurnCount() {
        return this.turnCount;
    }
}
