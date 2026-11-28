package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: UiTreeJson.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J2\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b0\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b`\u00172\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0002¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/UiTreeJson;", "", "<init>", "()V", "windows", "Lkotlinx/serialization/json/JsonArray;", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "node", "Lkotlinx/serialization/json/JsonObject;", "n", "Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;", "shallow", "changes", "before", "current", "sameWindows", "", "a", "b", "index", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "", "Lcom/wangzan101/mika/core/screen/uistate/UiWindowTree;", "parent", "path", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UiTreeJson {
    public static final UiTreeJson INSTANCE = new UiTreeJson();

    private UiTreeJson() {
    }

    private final JsonObject node(UiTreeNode n) {
        Map mapMapOf;
        JsonObject jsonObjectShallow = shallow(n);
        if (n.getChildren().isEmpty()) {
            mapMapOf = MapsKt.emptyMap();
        } else {
            List<UiTreeNode> children = n.getChildren();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(children, 10));
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                arrayList.add(node((UiTreeNode) it.next()));
            }
            mapMapOf = MapsKt.mapOf(TuplesKt.to("children", new JsonArray(arrayList)));
        }
        return new JsonObject(MapsKt.plus(jsonObjectShallow, mapMapOf));
    }

    public final JsonObject changes(ScreenSnapshot before, ScreenSnapshot current) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(current, "current");
        LinkedHashMap<String, UiTreeNode> linkedHashMapIndex = index(before.getWindows());
        LinkedHashMap<String, UiTreeNode> linkedHashMapIndex2 = index(current.getWindows());
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        LinkedHashMap<String, UiTreeNode> linkedHashMap = linkedHashMapIndex2;
        for (Map.Entry<String, UiTreeNode> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            UiTreeNode value = entry.getValue();
            UiTreeNode uiTreeNode = linkedHashMapIndex.get(key);
            if (uiTreeNode == null) {
                UiTreeJson uiTreeJson = INSTANCE;
                if (!linkedHashMap.containsKey(uiTreeJson.parent(key)) || linkedHashMapIndex.containsKey(uiTreeJson.parent(key))) {
                }
            }
            if (uiTreeNode != null) {
                UiTreeJson uiTreeJson2 = INSTANCE;
                if (!Intrinsics.areEqual(uiTreeJson2.shallow(uiTreeNode), uiTreeJson2.shallow(value))) {
                }
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "path", key);
            UiTreeJson uiTreeJson3 = INSTANCE;
            jsonObjectBuilder.put("node", uiTreeNode == null ? uiTreeJson3.node(value) : uiTreeJson3.shallow(value));
            jsonArrayBuilder.add(jsonObjectBuilder.build());
        }
        JsonArray jsonArrayBuild = jsonArrayBuilder.build();
        Set<String> setKeySet = linkedHashMapIndex.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : setKeySet) {
            if (!linkedHashMap.containsKey((String) obj)) {
                linkedHashSet.add(obj);
            }
        }
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        JsonArrayBuilder jsonArrayBuilder2 = new JsonArrayBuilder();
        Iterator it = linkedHashSet2.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            if (!linkedHashSet2.contains(INSTANCE.parent(str))) {
                jsonArrayBuilder2.add(JsonElementKt.JsonPrimitive(str));
            }
        }
        JsonArray jsonArrayBuild2 = jsonArrayBuilder2.build();
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        jsonObjectBuilder2.put("updated", jsonArrayBuild);
        jsonObjectBuilder2.put("removed", jsonArrayBuild2);
        return jsonObjectBuilder2.build();
    }

    public final boolean sameWindows(ScreenSnapshot a, ScreenSnapshot b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        List<UiWindowTree> windows = a.getWindows();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(windows, 10));
        for (UiWindowTree uiWindowTree : windows) {
            arrayList.add(CollectionsKt.listOf(Integer.valueOf(uiWindowTree.getId()), uiWindowTree.getType(), Integer.valueOf(uiWindowTree.getLayer()), uiWindowTree.getTitle(), uiWindowTree.getPackageName(), Boolean.valueOf(uiWindowTree.getActive()), Boolean.valueOf(uiWindowTree.getFocused())));
        }
        ArrayList arrayList2 = arrayList;
        List<UiWindowTree> windows2 = b.getWindows();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(windows2, 10));
        for (UiWindowTree uiWindowTree2 : windows2) {
            arrayList3.add(CollectionsKt.listOf(Integer.valueOf(uiWindowTree2.getId()), uiWindowTree2.getType(), Integer.valueOf(uiWindowTree2.getLayer()), uiWindowTree2.getTitle(), uiWindowTree2.getPackageName(), Boolean.valueOf(uiWindowTree2.getActive()), Boolean.valueOf(uiWindowTree2.getFocused())));
        }
        return Intrinsics.areEqual(arrayList2, arrayList3);
    }

    private final LinkedHashMap<String, UiTreeNode> index(List<UiWindowTree> windows) {
        LinkedHashMap<String, UiTreeNode> linkedHashMap = new LinkedHashMap<>();
        for (UiWindowTree uiWindowTree : windows) {
            index$lambda$16$walk(linkedHashMap, "w" + uiWindowTree.getId(), uiWindowTree.getNodes());
        }
        return linkedHashMap;
    }

    private static final void index$lambda$16$walk(LinkedHashMap<String, UiTreeNode> linkedHashMap, String str, List<UiTreeNode> list) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiTreeNode uiTreeNode = (UiTreeNode) obj;
            String str2 = str + "/" + i;
            linkedHashMap.put(str2, uiTreeNode);
            index$lambda$16$walk(linkedHashMap, str2, uiTreeNode.getChildren());
            i = i2;
        }
    }

    private final String parent(String path) {
        return StringsKt.substringBeforeLast(path, IOUtils.DIR_SEPARATOR_UNIX, "");
    }

    public final JsonArray windows(ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (UiWindowTree uiWindowTree : s.getWindows()) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", Integer.valueOf(uiWindowTree.getId()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", uiWindowTree.getType());
            JsonElementBuildersKt.put(jsonObjectBuilder, "layer", Integer.valueOf(uiWindowTree.getLayer()));
            String title = uiWindowTree.getTitle();
            if (title != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, title);
            }
            String packageName = uiWindowTree.getPackageName();
            if (packageName != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "packageName", packageName);
            }
            if (uiWindowTree.getActive()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "active", (Boolean) true);
            }
            if (uiWindowTree.getFocused()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "focused", (Boolean) true);
            }
            List<UiTreeNode> nodes = uiWindowTree.getNodes();
            UiTreeJson uiTreeJson = INSTANCE;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(nodes, 10));
            Iterator<T> it = nodes.iterator();
            while (it.hasNext()) {
                arrayList.add(uiTreeJson.node((UiTreeNode) it.next()));
            }
            jsonObjectBuilder.put("nodes", new JsonArray(arrayList));
            jsonArrayBuilder.add(jsonObjectBuilder.build());
        }
        return jsonArrayBuilder.build();
    }

    private final JsonObject shallow(UiTreeNode n) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, n.getRole());
        String ref = n.getRef();
        if (ref != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "ref", ref);
        }
        if (n.getClickable()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "clickable", (Boolean) true);
        }
        if (n.getEditable()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "editable", (Boolean) true);
        }
        if (n.getScrollable()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "scrollable", (Boolean) true);
        }
        if (n.getCheckable()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, UiStates.CHECKED, Boolean.valueOf(n.getChecked()));
        }
        if (n.getSelected()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, UiStates.SELECTED, (Boolean) true);
        }
        if (!n.getEnabled()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, (Boolean) false);
        }
        if (n.getFocused()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "focused", (Boolean) true);
        }
        if (n.getSecret()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "secret", (Boolean) true);
        }
        if (n.getWheel()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "wheel", (Boolean) true);
        }
        return jsonObjectBuilder.build();
    }
}
