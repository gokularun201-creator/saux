package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0006H&J\b\u0010\f\u001a\u00020\rH&J&\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/RouteStore;", "", McpCategory.ALL, "", "Lcom/wangzan101/mika/core/learn/replay/Route;", "put", "", "r", "remove", "id", "", "clear", "count", "", "update", "change", "Lkotlin/Function1;", "putReplacing", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RouteStore {
    List<Route> all();

    void clear();

    int count();

    void put(Route r);

    void putReplacing(Route r);

    void remove(String id);

    void update(String id, Function1<? super Route, Route> change);

    /* JADX INFO: compiled from: RouteStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void update(RouteStore routeStore, String id, Function1<? super Route, Route> change) {
            Object next;
            Route routeInvoke;
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(change, "change");
            Iterator<T> it = routeStore.all().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Route) next).getId(), id));
            Route route = (Route) next;
            if (route == null || (routeInvoke = change.invoke(route)) == null) {
                return;
            }
            routeStore.put(routeInvoke);
        }

        public static void putReplacing(RouteStore routeStore, Route r) {
            Intrinsics.checkNotNullParameter(r, "r");
            List<Route> listAll = routeStore.all();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAll) {
                if (Intrinsics.areEqual(((Route) obj).getTemplate(), r.getTemplate())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            routeStore.put(RouteStoreKt.replacing(r, arrayList2));
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (!Intrinsics.areEqual(((Route) obj2).getId(), r.getId())) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                routeStore.remove(((Route) it.next()).getId());
            }
        }
    }
}
