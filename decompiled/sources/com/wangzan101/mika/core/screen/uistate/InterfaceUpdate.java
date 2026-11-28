package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: InterfaceUpdate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/InterfaceUpdate;", "", "<init>", "()V", "between", "Lkotlinx/serialization/json/JsonObject;", "base", "Lcom/wangzan101/mika/core/screen/uistate/ModelSnapshot;", "current", "baseVisible", "", "maxElements", "", "flags", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "s", "ref", "", "e", "Lkotlinx/serialization/json/JsonElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterfaceUpdate {
    public static final InterfaceUpdate INSTANCE = new InterfaceUpdate();

    private InterfaceUpdate() {
    }

    public static /* synthetic */ JsonObject between$default(InterfaceUpdate interfaceUpdate, ModelSnapshot modelSnapshot, ModelSnapshot modelSnapshot2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 200;
        }
        return interfaceUpdate.between(modelSnapshot, modelSnapshot2, z, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final JsonObject between(ModelSnapshot base, ModelSnapshot current, boolean baseVisible, int maxElements) {
        JsonObject jsonObjectChanges;
        Intrinsics.checkNotNullParameter(current, "current");
        JsonArray jsonArrayComponent1 = ScreenJson.INSTANCE.elements(current.getScreen(), Integer.MAX_VALUE).component1();
        if (base == null || !baseVisible || !Intrinsics.areEqual(base.getPort().getPackageName(), current.getPort().getPackageName())) {
            return between$full(current, jsonArrayComponent1, maxElements);
        }
        if (!current.getScreen().getWindows().isEmpty() && !UiTreeJson.INSTANCE.sameWindows(base.getScreen(), current.getScreen())) {
            return between$full(current, jsonArrayComponent1, maxElements);
        }
        JsonArray first = ScreenJson.INSTANCE.elements(base.getScreen(), Integer.MAX_VALUE).getFirst();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(first, 10)), 16));
        for (JsonElement jsonElement : first) {
            linkedHashMap.put(ref(jsonElement), jsonElement);
        }
        JsonArray jsonArray = jsonArrayComponent1;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(jsonArray, 10)), 16));
        for (JsonElement jsonElement2 : jsonArray) {
            linkedHashMap2.put(ref(jsonElement2), jsonElement2);
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement3 : jsonArray) {
            if (!linkedHashMap.containsKey(INSTANCE.ref(jsonElement3))) {
                arrayList.add(jsonElement3);
            }
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!linkedHashMap2.containsKey(entry.getKey())) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        Collection<JsonElement> collectionValues = linkedHashMap3.values();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        for (JsonElement jsonElement4 : collectionValues) {
            Intrinsics.checkNotNull(jsonElement4, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            JsonObject jsonObject = (JsonObject) jsonElement4;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ref", INSTANCE.ref(jsonElement4));
            JsonElement jsonElement5 = (JsonElement) jsonObject.get((Object) "name");
            if (jsonElement5 != null) {
                jsonObjectBuilder.put("name", jsonElement5);
            }
            JsonElement jsonElement6 = (JsonElement) jsonObject.get((Object) InterfacesKt.DESCRIBED_ROLE);
            if (jsonElement6 != null) {
                jsonObjectBuilder.put(InterfacesKt.DESCRIBED_ROLE, jsonElement6);
            }
            arrayList3.add(jsonObjectBuilder.build());
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (true) {
            jsonObjectChanges = null;
            if (!it.hasNext()) {
                break;
            }
            JsonElement next = it.next();
            JsonElement jsonElement7 = (JsonElement) linkedHashMap.get(INSTANCE.ref(next));
            if (jsonElement7 != null && !Intrinsics.areEqual(jsonElement7, next)) {
                Intrinsics.checkNotNull(jsonElement7, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                JsonPrimitive JsonPrimitive = (JsonElement) ((JsonObject) jsonElement7).get((Object) "name");
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                JsonObject jsonObject2 = (JsonObject) next;
                if (!Intrinsics.areEqual(JsonPrimitive, jsonObject2.get((Object) "name"))) {
                    Map map = (Map) next;
                    if (JsonPrimitive == null) {
                        JsonPrimitive = JsonElementKt.JsonPrimitive("");
                    }
                    jsonObject2 = new JsonObject(MapsKt.plus(map, TuplesKt.to("was", JsonPrimitive)));
                }
                jsonObjectChanges = jsonObject2;
            }
            if (jsonObjectChanges != null) {
                arrayList5.add(jsonObjectChanges);
            }
        }
        ArrayList arrayList6 = arrayList5;
        if (new JsonArray(arrayList2).toString().length() + new JsonArray(arrayList4).toString().length() + new JsonArray(arrayList6).toString().length() > ((double) jsonArrayComponent1.toString().length()) * 0.5d) {
            return between$full(current, jsonArrayComponent1, maxElements);
        }
        jsonObjectChanges = current.getScreen().getWindows().isEmpty() ? null : UiTreeJson.INSTANCE.changes(base.getScreen(), current.getScreen());
        if (jsonObjectChanges != null && jsonObjectChanges.toString().length() > ((double) UiTreeJson.INSTANCE.windows(current.getScreen()).toString().length()) * 0.5d) {
            return between$full(current, jsonArrayComponent1, maxElements);
        }
        List listTake = CollectionsKt.take(arrayList2, maxElements);
        List listTake2 = CollectionsKt.take(arrayList6, RangesKt.coerceAtLeast(maxElements - listTake.size(), 0));
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "snapshotId", current.getSnapshotId());
        JsonElementBuildersKt.put(jsonObjectBuilder2, "base", base.getSnapshotId());
        JsonElementBuildersKt.put(jsonObjectBuilder2, ScreenFamily.APP_PLACE, current.getPort().getPackageName());
        JsonElementBuildersKt.put(jsonObjectBuilder2, "full", (Boolean) false);
        INSTANCE.flags(jsonObjectBuilder2, current);
        jsonObjectBuilder2.put("added", new JsonArray(listTake));
        jsonObjectBuilder2.put("removed", new JsonArray(arrayList4));
        jsonObjectBuilder2.put("changed", new JsonArray(listTake2));
        JsonElementBuildersKt.put(jsonObjectBuilder2, "unchanged", Integer.valueOf((jsonArrayComponent1.size() - arrayList2.size()) - arrayList6.size()));
        if (listTake.size() + listTake2.size() < arrayList2.size() + arrayList6.size()) {
            JsonElementBuildersKt.put(jsonObjectBuilder2, "truncated", (Boolean) true);
        }
        if (jsonObjectChanges != null) {
            jsonObjectBuilder2.put("treeChanges", jsonObjectChanges);
        }
        return jsonObjectBuilder2.build();
    }

    private final void flags(JsonObjectBuilder jsonObjectBuilder, ModelSnapshot modelSnapshot) {
        if (modelSnapshot.getPort().getChangedDuringRead()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "screenChangedDuringRead", (Boolean) true);
        }
    }

    private final String ref(JsonElement e) {
        Intrinsics.checkNotNull(e, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        Object obj = ((JsonObject) e).get((Object) "ref");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
        return ((JsonPrimitive) obj).getContent();
    }

    private static final JsonObject between$full(ModelSnapshot modelSnapshot, JsonArray jsonArray, int i) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "snapshotId", modelSnapshot.getSnapshotId());
        JsonElementBuildersKt.put(jsonObjectBuilder, ScreenFamily.APP_PLACE, modelSnapshot.getPort().getPackageName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "full", (Boolean) true);
        INSTANCE.flags(jsonObjectBuilder, modelSnapshot);
        jsonObjectBuilder.put("elements", new JsonArray(CollectionsKt.take(jsonArray, i)));
        JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boolean.valueOf(jsonArray.size() > i));
        if (!modelSnapshot.getScreen().getWindows().isEmpty()) {
            jsonObjectBuilder.put("tree", UiTreeJson.INSTANCE.windows(modelSnapshot.getScreen()));
        }
        return jsonObjectBuilder.build();
    }
}
