package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016JN\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/model/GroupMember;", "", "configId", "", "priority", "", "weight", PocketGuardManager.ENABLED, "", "reasoningEffort", "costRank", "<init>", "(Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/Integer;)V", "getConfigId", "()Ljava/lang/String;", "getPriority", "()I", "getWeight", "getEnabled", "()Z", "getReasoningEffort", "getCostRank", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/Integer;)Lcom/wangzan101/mika/core/model/GroupMember;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GroupMember {
    private final String configId;
    private final Integer costRank;
    private final boolean enabled;
    private final int priority;
    private final String reasoningEffort;
    private final int weight;

    public static /* synthetic */ GroupMember copy$default(GroupMember groupMember, String str, int i, int i2, boolean z, String str2, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = groupMember.configId;
        }
        if ((i3 & 2) != 0) {
            i = groupMember.priority;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = groupMember.weight;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            z = groupMember.enabled;
        }
        boolean z2 = z;
        if ((i3 & 16) != 0) {
            str2 = groupMember.reasoningEffort;
        }
        String str3 = str2;
        if ((i3 & 32) != 0) {
            num = groupMember.costRank;
        }
        return groupMember.copy(str, i4, i5, z2, str3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigId() {
        return this.configId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReasoningEffort() {
        return this.reasoningEffort;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getCostRank() {
        return this.costRank;
    }

    public final GroupMember copy(String configId, int priority, int weight, boolean enabled, String reasoningEffort, Integer costRank) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        return new GroupMember(configId, priority, weight, enabled, reasoningEffort, costRank);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupMember)) {
            return false;
        }
        GroupMember groupMember = (GroupMember) other;
        return Intrinsics.areEqual(this.configId, groupMember.configId) && this.priority == groupMember.priority && this.weight == groupMember.weight && this.enabled == groupMember.enabled && Intrinsics.areEqual(this.reasoningEffort, groupMember.reasoningEffort) && Intrinsics.areEqual(this.costRank, groupMember.costRank);
    }

    public int hashCode() {
        int iHashCode = ((((((this.configId.hashCode() * 31) + Integer.hashCode(this.priority)) * 31) + Integer.hashCode(this.weight)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str = this.reasoningEffort;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.costRank;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "GroupMember(configId=" + this.configId + ", priority=" + this.priority + ", weight=" + this.weight + ", enabled=" + this.enabled + ", reasoningEffort=" + this.reasoningEffort + ", costRank=" + this.costRank + ")";
    }

    public GroupMember(String configId, int i, int i2, boolean z, String str, Integer num) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        this.configId = configId;
        this.priority = i;
        this.weight = i2;
        this.enabled = z;
        this.reasoningEffort = str;
        this.costRank = num;
    }

    public /* synthetic */ GroupMember(String str, int i, int i2, boolean z, String str2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 1 : i2, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? null : str2, (i3 & 32) != 0 ? null : num);
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getReasoningEffort() {
        return this.reasoningEffort;
    }

    public final Integer getCostRank() {
        return this.costRank;
    }
}
