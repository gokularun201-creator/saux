package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelNeed;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J)\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/agent/ModelPool;", "", "members", "", "Lcom/wangzan101/mika/core/agent/PoolMember;", "getMembers", "()Ljava/util/List;", "groupName", "", "getGroupName", "()Ljava/lang/String;", "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "ordered", "need", "Lcom/wangzan101/mika/core/model/ModelNeed;", "noteResult", "", "member", "latencyMs", "", "error", "", "(Lcom/wangzan101/mika/core/agent/PoolMember;Ljava/lang/Long;Ljava/lang/Throwable;)V", "owns", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ModelPool {
    Capabilities getCapabilities();

    String getGroupName();

    List<PoolMember> getMembers();

    void noteResult(PoolMember member, Long latencyMs, Throwable error);

    List<PoolMember> ordered(ModelNeed need);

    boolean owns(ChatModel model);
}
