package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.MemberKey;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010!\u001a\u00020\u000bHÆ\u0003JL\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/agent/PoolMember;", "", "key", "Lcom/wangzan101/mika/core/model/MemberKey;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "priority", "", "weight", "costRank", "providerName", "", "<init>", "(Lcom/wangzan101/mika/core/model/MemberKey;Lcom/wangzan101/mika/core/model/ChatModel;IILjava/lang/Integer;Ljava/lang/String;)V", "getKey", "()Lcom/wangzan101/mika/core/model/MemberKey;", "getModel", "()Lcom/wangzan101/mika/core/model/ChatModel;", "getPriority", "()I", "getWeight", "getCostRank", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProviderName", "()Ljava/lang/String;", "label", "getLabel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/wangzan101/mika/core/model/MemberKey;Lcom/wangzan101/mika/core/model/ChatModel;IILjava/lang/Integer;Ljava/lang/String;)Lcom/wangzan101/mika/core/agent/PoolMember;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PoolMember {
    private final Integer costRank;
    private final MemberKey key;
    private final ChatModel model;
    private final int priority;
    private final String providerName;
    private final int weight;

    public static /* synthetic */ PoolMember copy$default(PoolMember poolMember, MemberKey memberKey, ChatModel chatModel, int i, int i2, Integer num, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            memberKey = poolMember.key;
        }
        if ((i3 & 2) != 0) {
            chatModel = poolMember.model;
        }
        ChatModel chatModel2 = chatModel;
        if ((i3 & 4) != 0) {
            i = poolMember.priority;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = poolMember.weight;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            num = poolMember.costRank;
        }
        Integer num2 = num;
        if ((i3 & 32) != 0) {
            str = poolMember.providerName;
        }
        return poolMember.copy(memberKey, chatModel2, i4, i5, num2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MemberKey getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChatModel getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCostRank() {
        return this.costRank;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProviderName() {
        return this.providerName;
    }

    public final PoolMember copy(MemberKey key, ChatModel model, int priority, int weight, Integer costRank, String providerName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        return new PoolMember(key, model, priority, weight, costRank, providerName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoolMember)) {
            return false;
        }
        PoolMember poolMember = (PoolMember) other;
        return Intrinsics.areEqual(this.key, poolMember.key) && Intrinsics.areEqual(this.model, poolMember.model) && this.priority == poolMember.priority && this.weight == poolMember.weight && Intrinsics.areEqual(this.costRank, poolMember.costRank) && Intrinsics.areEqual(this.providerName, poolMember.providerName);
    }

    public int hashCode() {
        int iHashCode = ((((((this.key.hashCode() * 31) + this.model.hashCode()) * 31) + Integer.hashCode(this.priority)) * 31) + Integer.hashCode(this.weight)) * 31;
        Integer num = this.costRank;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.providerName.hashCode();
    }

    public String toString() {
        return "PoolMember(key=" + this.key + ", model=" + this.model + ", priority=" + this.priority + ", weight=" + this.weight + ", costRank=" + this.costRank + ", providerName=" + this.providerName + ")";
    }

    public PoolMember(MemberKey key, ChatModel model, int i, int i2, Integer num, String providerName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        this.key = key;
        this.model = model;
        this.priority = i;
        this.weight = i2;
        this.costRank = num;
        this.providerName = providerName;
    }

    public final MemberKey getKey() {
        return this.key;
    }

    public final ChatModel getModel() {
        return this.model;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final Integer getCostRank() {
        return this.costRank;
    }

    public /* synthetic */ PoolMember(MemberKey memberKey, ChatModel chatModel, int i, int i2, Integer num, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(memberKey, chatModel, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 1 : i2, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? "" : str);
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final String getLabel() {
        if (this.providerName.length() == 0) {
            return this.key.getModel();
        }
        return this.providerName + " · " + this.key.getModel();
    }
}
