package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolGroups.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000eJ\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolGroups;", "", "<init>", "()V", "SCREENS", "", "layout", "", "Lcom/wangzan101/mika/core/model/ToolSpec;", "slots", "Lcom/wangzan101/mika/core/tool/ToolGroups$Slot;", UiStates.EXPANDED, "", "extra", "", "order", "Slot", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolGroups {
    public static final ToolGroups INSTANCE = new ToolGroups();
    public static final String SCREENS = "screens";

    private ToolGroups() {
    }

    /* JADX INFO: compiled from: ToolGroups.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolGroups$Slot;", "", "full", "Lcom/wangzan101/mika/core/model/ToolSpec;", "entry", ProviderStore.USE_GROUP, "", "<init>", "(Lcom/wangzan101/mika/core/model/ToolSpec;Lcom/wangzan101/mika/core/model/ToolSpec;Ljava/lang/String;)V", "getFull", "()Lcom/wangzan101/mika/core/model/ToolSpec;", "getEntry", "getGroup", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Slot {
        private final ToolSpec entry;
        private final ToolSpec full;
        private final String group;

        public Slot(ToolSpec full, ToolSpec toolSpec, String str) {
            Intrinsics.checkNotNullParameter(full, "full");
            this.full = full;
            this.entry = toolSpec;
            this.group = str;
        }

        public final ToolSpec getEntry() {
            return this.entry;
        }

        public final ToolSpec getFull() {
            return this.full;
        }

        public final String getGroup() {
            return this.group;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List layout$default(ToolGroups toolGroups, List list, Set set, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return toolGroups.layout(list, set, map);
    }

    public final List<ToolSpec> layout(List<Slot> slots, Set<String> expanded, Map<String, ? extends List<ToolSpec>> extra) {
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(slots, "slots");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        Intrinsics.checkNotNullParameter(extra, "extra");
        List<String> listOrder = order(slots);
        ArrayList arrayList = new ArrayList();
        for (String str : listOrder) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : slots) {
                if (Intrinsics.areEqual(((Slot) obj).getGroup(), str)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            if (str == null || expanded.contains(str)) {
                ArrayList arrayList4 = arrayList3;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    arrayList5.add(((Slot) it.next()).getFull());
                }
                ArrayList arrayList6 = arrayList5;
                List<ToolSpec> listEmptyList = extra.get(str);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                arrayListPlus = CollectionsKt.plus((Collection) arrayList6, (Iterable) listEmptyList);
            } else {
                ArrayList arrayList7 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    ToolSpec entry = ((Slot) it2.next()).getEntry();
                    if (entry != null) {
                        arrayList7.add(entry);
                    }
                }
                arrayListPlus = arrayList7;
            }
            CollectionsKt.addAll(arrayList, arrayListPlus);
        }
        return arrayList;
    }

    public final List<String> order(List<Slot> slots) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{null, "screens"});
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = slots.iterator();
        while (it.hasNext()) {
            String group = ((Slot) it.next()).getGroup();
            if (group != null) {
                arrayList.add(group);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!Intrinsics.areEqual((String) obj, "screens")) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.distinct(arrayList2));
    }
}
