package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.MemberKey;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\f\u001a\u00020\u0006Rb\u0010\u0004\u001aV\u0012\u0004\u0012\u00020\u0006\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t0\u0005j*\u0012\u0004\u0012\u00020\u0006\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/agent/GroupWeights;", "", "<init>", "()V", "perGroup", "Ljava/util/HashMap;", "", "Lcom/wangzan101/mika/core/model/MemberKey;", "", "Lkotlin/collections/HashMap;", "forGroup", "", "groupId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroupWeights {
    private final HashMap<String, HashMap<MemberKey, Integer>> perGroup = new HashMap<>();

    public final synchronized Map<MemberKey, Integer> forGroup(String groupId) {
        HashMap<MemberKey, Integer> map;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        HashMap<String, HashMap<MemberKey, Integer>> map2 = this.perGroup;
        map = map2.get(groupId);
        if (map == null) {
            map = new HashMap<>();
            map2.put(groupId, map);
        }
        return map;
    }
}
