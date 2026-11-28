package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.MemberKey;
import com.wangzan101.mika.core.model.ModelNeed;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J)\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/agent/SingleMemberPool;", "Lcom/wangzan101/mika/core/agent/ModelPool;", "members", "", "Lcom/wangzan101/mika/core/agent/PoolMember;", "<init>", "(Ljava/util/List;)V", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "(Lcom/wangzan101/mika/core/model/ChatModel;)V", "getMembers", "()Ljava/util/List;", "groupName", "", "getGroupName", "()Ljava/lang/String;", "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "ordered", "need", "Lcom/wangzan101/mika/core/model/ModelNeed;", "noteResult", "", "member", "latencyMs", "", "error", "", "(Lcom/wangzan101/mika/core/agent/PoolMember;Ljava/lang/Long;Ljava/lang/Throwable;)V", "owns", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SingleMemberPool implements ModelPool {
    private final String groupName;
    private final List<PoolMember> members;

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public void noteResult(PoolMember member, Long latencyMs, Throwable error) {
        Intrinsics.checkNotNullParameter(member, "member");
    }

    public SingleMemberPool(List<PoolMember> members) {
        Intrinsics.checkNotNullParameter(members, "members");
        this.members = members;
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public List<PoolMember> getMembers() {
        return this.members;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SingleMemberPool(ChatModel model) {
        this((List<PoolMember>) CollectionsKt.listOf(new PoolMember(new MemberKey("", model.getName()), model, 0, 0, null, null, 60, null)));
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public String getGroupName() {
        return this.groupName;
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool, com.wangzan101.mika.core.model.ChatModel
    public Capabilities getCapabilities() {
        return ((PoolMember) CollectionsKt.first((List) getMembers())).getModel().getCapabilities();
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public List<PoolMember> ordered(ModelNeed need) {
        Intrinsics.checkNotNullParameter(need, "need");
        return getMembers();
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public boolean owns(ChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List<PoolMember> members = getMembers();
        if ((members instanceof Collection) && members.isEmpty()) {
            return false;
        }
        Iterator<T> it = members.iterator();
        while (it.hasNext()) {
            if (((PoolMember) it.next()).getModel() == model) {
                return true;
            }
        }
        return false;
    }
}
