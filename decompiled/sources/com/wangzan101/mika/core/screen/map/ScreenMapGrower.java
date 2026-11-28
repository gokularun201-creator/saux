package com.wangzan101.mika.core.screen.map;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenMapGrower.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/ScreenMapGrower;", "", "<init>", "()V", "grow", "", "store", "Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;", "fragments", "", "", "Lcom/wangzan101/mika/core/screen/map/ScreenGraph;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenMapGrower {
    public static final ScreenMapGrower INSTANCE = new ScreenMapGrower();

    private ScreenMapGrower() {
    }

    public final void grow(ScreenMapStore store, Map<String, ScreenGraph> fragments) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        for (Map.Entry<String, ScreenGraph> entry : fragments.entrySet()) {
            String key = entry.getKey();
            ScreenGraph value = entry.getValue();
            if (!value.getNodes().isEmpty()) {
                ScreenGraph screenGraphLoad = store.load(key);
                if (screenGraphLoad == null) {
                    screenGraphLoad = new ScreenGraph(key, MapsKt.emptyMap());
                }
                store.save(key, screenGraphLoad.mergedWith(value));
            }
        }
    }
}
