package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FollowUpQueue.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00061"}, d2 = {"Lcom/wangzan101/mika/task/QueuedFollowUp;", "", "id", "", TerminalActivity.EXTRA_CONVERSATION, "text", "createdAt", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/task/QueuedSource;", "claimed", "", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "channelPeer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "channelMessageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/wangzan101/mika/task/QueuedSource;ZLcom/wangzan101/mika/core/run/RunProvenance;Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getConversationId", "getText", "getCreatedAt", "()J", "getSource", "()Lcom/wangzan101/mika/task/QueuedSource;", "getClaimed", "()Z", "getProvenance", "()Lcom/wangzan101/mika/core/run/RunProvenance;", "getChannelPeer", "()Lcom/wangzan101/mika/core/run/ChannelPeer;", "getChannelMessageId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QueuedFollowUp {
    public static final int $stable = 8;
    private final String channelMessageId;
    private final ChannelPeer channelPeer;
    private final boolean claimed;
    private final String conversationId;
    private final long createdAt;
    private final String id;
    private final RunProvenance provenance;
    private final QueuedSource source;
    private final String text;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QueuedSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getClaimed() {
        return this.claimed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RunProvenance getProvenance() {
        return this.provenance;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ChannelPeer getChannelPeer() {
        return this.channelPeer;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getChannelMessageId() {
        return this.channelMessageId;
    }

    public final QueuedFollowUp copy(String id, String conversationId, String text, long createdAt, QueuedSource source, boolean claimed, RunProvenance provenance, ChannelPeer channelPeer, String channelMessageId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        return new QueuedFollowUp(id, conversationId, text, createdAt, source, claimed, provenance, channelPeer, channelMessageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueuedFollowUp)) {
            return false;
        }
        QueuedFollowUp queuedFollowUp = (QueuedFollowUp) other;
        return Intrinsics.areEqual(this.id, queuedFollowUp.id) && Intrinsics.areEqual(this.conversationId, queuedFollowUp.conversationId) && Intrinsics.areEqual(this.text, queuedFollowUp.text) && this.createdAt == queuedFollowUp.createdAt && this.source == queuedFollowUp.source && this.claimed == queuedFollowUp.claimed && Intrinsics.areEqual(this.provenance, queuedFollowUp.provenance) && Intrinsics.areEqual(this.channelPeer, queuedFollowUp.channelPeer) && Intrinsics.areEqual(this.channelMessageId, queuedFollowUp.channelMessageId);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.claimed)) * 31) + this.provenance.hashCode()) * 31;
        ChannelPeer channelPeer = this.channelPeer;
        int iHashCode2 = (iHashCode + (channelPeer == null ? 0 : channelPeer.hashCode())) * 31;
        String str = this.channelMessageId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "QueuedFollowUp(id=" + this.id + ", conversationId=" + this.conversationId + ", text=" + this.text + ", createdAt=" + this.createdAt + ", source=" + this.source + ", claimed=" + this.claimed + ", provenance=" + this.provenance + ", channelPeer=" + this.channelPeer + ", channelMessageId=" + this.channelMessageId + ")";
    }

    public QueuedFollowUp(String id, String conversationId, String text, long j, QueuedSource source, boolean z, RunProvenance provenance, ChannelPeer channelPeer, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        this.id = id;
        this.conversationId = conversationId;
        this.text = text;
        this.createdAt = j;
        this.source = source;
        this.claimed = z;
        this.provenance = provenance;
        this.channelPeer = channelPeer;
        this.channelMessageId = str;
    }

    public final String getId() {
        return this.id;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getText() {
        return this.text;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ QueuedFollowUp(String str, String str2, String str3, long j, QueuedSource queuedSource, boolean z, RunProvenance runProvenance, ChannelPeer channelPeer, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        RunProvenance runProvenance2;
        long j2 = (i & 8) != 0 ? 0L : j;
        QueuedSource queuedSource2 = (i & 16) != 0 ? QueuedSource.Explicit : queuedSource;
        boolean z2 = (i & 32) != 0 ? false : z;
        RunOrigin runOrigin = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if ((i & 64) != 0) {
            runProvenance2 = new RunProvenance(runOrigin, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        } else {
            runProvenance2 = runProvenance;
        }
        this(str, str2, str3, j2, queuedSource2, z2, runProvenance2, (i & 128) != 0 ? null : channelPeer, (i & 256) != 0 ? null : str4);
    }

    public final QueuedSource getSource() {
        return this.source;
    }

    public final boolean getClaimed() {
        return this.claimed;
    }

    public final RunProvenance getProvenance() {
        return this.provenance;
    }

    public final ChannelPeer getChannelPeer() {
        return this.channelPeer;
    }

    public final String getChannelMessageId() {
        return this.channelMessageId;
    }
}
