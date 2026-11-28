package com.wangzan101.mika.chat;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J~\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0010HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001f\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationSummary;", "", "id", "", TerminalActivity.EXTRA_TITLE, "updatedAt", "", "pinnedAt", "page", "Lcom/wangzan101/mika/chat/PageOrigin;", "branchOf", "Lcom/wangzan101/mika/chat/BranchOrigin;", "archivedAt", HelperHandoff.KEY_RESTORED_AT, "projectId", "turnCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/wangzan101/mika/chat/PageOrigin;Lcom/wangzan101/mika/chat/BranchOrigin;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getTitle", "getUpdatedAt", "()J", "getPinnedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPage", "()Lcom/wangzan101/mika/chat/PageOrigin;", "getBranchOf", "()Lcom/wangzan101/mika/chat/BranchOrigin;", "getArchivedAt", "getRestoredAt", "getProjectId", "getTurnCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/wangzan101/mika/chat/PageOrigin;Lcom/wangzan101/mika/chat/BranchOrigin;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)Lcom/wangzan101/mika/chat/ConversationSummary;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConversationSummary {
    public static final int $stable = 0;
    private final Long archivedAt;
    private final BranchOrigin branchOf;
    private final String id;
    private final PageOrigin page;
    private final Long pinnedAt;
    private final String projectId;
    private final Long restoredAt;
    private final String title;
    private final int turnCount;
    private final long updatedAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getTurnCount() {
        return this.turnCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getPinnedAt() {
        return this.pinnedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PageOrigin getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BranchOrigin getBranchOf() {
        return this.branchOf;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getArchivedAt() {
        return this.archivedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getRestoredAt() {
        return this.restoredAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProjectId() {
        return this.projectId;
    }

    public final ConversationSummary copy(String id, String title, long updatedAt, Long pinnedAt, PageOrigin page, BranchOrigin branchOf, Long archivedAt, Long restoredAt, String projectId, int turnCount) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ConversationSummary(id, title, updatedAt, pinnedAt, page, branchOf, archivedAt, restoredAt, projectId, turnCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationSummary)) {
            return false;
        }
        ConversationSummary conversationSummary = (ConversationSummary) other;
        return Intrinsics.areEqual(this.id, conversationSummary.id) && Intrinsics.areEqual(this.title, conversationSummary.title) && this.updatedAt == conversationSummary.updatedAt && Intrinsics.areEqual(this.pinnedAt, conversationSummary.pinnedAt) && Intrinsics.areEqual(this.page, conversationSummary.page) && Intrinsics.areEqual(this.branchOf, conversationSummary.branchOf) && Intrinsics.areEqual(this.archivedAt, conversationSummary.archivedAt) && Intrinsics.areEqual(this.restoredAt, conversationSummary.restoredAt) && Intrinsics.areEqual(this.projectId, conversationSummary.projectId) && this.turnCount == conversationSummary.turnCount;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.updatedAt)) * 31;
        Long l = this.pinnedAt;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        PageOrigin pageOrigin = this.page;
        int iHashCode3 = (iHashCode2 + (pageOrigin == null ? 0 : pageOrigin.hashCode())) * 31;
        BranchOrigin branchOrigin = this.branchOf;
        int iHashCode4 = (iHashCode3 + (branchOrigin == null ? 0 : branchOrigin.hashCode())) * 31;
        Long l2 = this.archivedAt;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.restoredAt;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.projectId;
        return ((iHashCode6 + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.turnCount);
    }

    public String toString() {
        return "ConversationSummary(id=" + this.id + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ", pinnedAt=" + this.pinnedAt + ", page=" + this.page + ", branchOf=" + this.branchOf + ", archivedAt=" + this.archivedAt + ", restoredAt=" + this.restoredAt + ", projectId=" + this.projectId + ", turnCount=" + this.turnCount + ")";
    }

    public ConversationSummary(String id, String title, long j, Long l, PageOrigin pageOrigin, BranchOrigin branchOrigin, Long l2, Long l3, String str, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id;
        this.title = title;
        this.updatedAt = j;
        this.pinnedAt = l;
        this.page = pageOrigin;
        this.branchOf = branchOrigin;
        this.archivedAt = l2;
        this.restoredAt = l3;
        this.projectId = str;
        this.turnCount = i;
    }

    public /* synthetic */ ConversationSummary(String str, String str2, long j, Long l, PageOrigin pageOrigin, BranchOrigin branchOrigin, Long l2, Long l3, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, (i2 & 8) != 0 ? null : l, (i2 & 16) != 0 ? null : pageOrigin, (i2 & 32) != 0 ? null : branchOrigin, (i2 & 64) != 0 ? null : l2, (i2 & 128) != 0 ? null : l3, (i2 & 256) != 0 ? null : str3, (i2 & 512) != 0 ? 0 : i);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final Long getPinnedAt() {
        return this.pinnedAt;
    }

    public final PageOrigin getPage() {
        return this.page;
    }

    public final BranchOrigin getBranchOf() {
        return this.branchOf;
    }

    public final Long getArchivedAt() {
        return this.archivedAt;
    }

    public final Long getRestoredAt() {
        return this.restoredAt;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final int getTurnCount() {
        return this.turnCount;
    }
}
