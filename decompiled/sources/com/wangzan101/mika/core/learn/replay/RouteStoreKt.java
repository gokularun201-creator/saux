package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u001c\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¨\u0006\t"}, d2 = {"samePath", "", "a", "Lcom/wangzan101/mika/core/learn/replay/Route;", "b", "replacing", "r", "old", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RouteStoreKt {
    public static final boolean samePath(Route a, Route b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.getSteps().size() == b.getSteps().size()) {
            List<Pair> listZip = CollectionsKt.zip(a.getSteps(), b.getSteps());
            if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                for (Pair pair : listZip) {
                    RouteStep routeStep = (RouteStep) pair.component1();
                    RouteStep routeStep2 = (RouteStep) pair.component2();
                    if (!Intrinsics.areEqual(routeStep.getTool(), routeStep2.getTool()) || !Intrinsics.areEqual(routeStep.getArgsJson(), routeStep2.getArgsJson()) || !Intrinsics.areEqual(routeStep.getTarget(), routeStep2.getTarget())) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final Route replacing(Route r, List<Route> old) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(old, "old");
        int successes = r.getSuccesses();
        List<Route> list = old;
        Iterator<T> it = list.iterator();
        Object obj = null;
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((Route) it.next()).getSuccesses());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((Route) it.next()).getSuccesses());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        Integer num = numValueOf;
        int iMax = Math.max(successes, num != null ? num.intValue() : 0);
        for (Object obj2 : list) {
            if (samePath((Route) obj2, r)) {
                obj = obj2;
                break;
            }
        }
        Route route = (Route) obj;
        return route == null ? r.copy((1983 & 1) != 0 ? r.id : null, (1983 & 2) != 0 ? r.template : null, (1983 & 4) != 0 ? r.slots : 0, (1983 & 8) != 0 ? r.packages : null, (1983 & 16) != 0 ? r.appVersions : null, (1983 & 32) != 0 ? r.steps : null, (1983 & 64) != 0 ? r.successes : iMax, (1983 & 128) != 0 ? r.consecutiveMisses : 0, (1983 & 256) != 0 ? r.missStep : null, (1983 & 512) != 0 ? r.disabled : false, (1983 & 1024) != 0 ? r.lastUsedMs : 0L) : r.copy((1983 & 1) != 0 ? r.id : null, (1983 & 2) != 0 ? r.template : null, (1983 & 4) != 0 ? r.slots : 0, (1983 & 8) != 0 ? r.packages : null, (1983 & 16) != 0 ? r.appVersions : null, (1983 & 32) != 0 ? r.steps : null, (1983 & 64) != 0 ? r.successes : iMax, (1983 & 128) != 0 ? r.consecutiveMisses : route.getConsecutiveMisses(), (1983 & 256) != 0 ? r.missStep : route.getMissStep(), (1983 & 512) != 0 ? r.disabled : route.getDisabled(), (1983 & 1024) != 0 ? r.lastUsedMs : 0L);
    }
}
