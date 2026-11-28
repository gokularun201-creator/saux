package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ScreenElementTable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/agent/ScreenElementTable;", "", "<init>", "()V", "KEY", "", "hasRows", "", "screen", "Lkotlinx/serialization/json/JsonObject;", "text", "result", PocketGuardManager.ENABLED, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenElementTable {
    public static final ScreenElementTable INSTANCE = new ScreenElementTable();
    public static final String KEY = "elementTables";

    private ScreenElementTable() {
    }

    public final boolean hasRows(JsonObject screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return (screen.get("elements") instanceof JsonArray) || (screen.get(KEY) instanceof JsonArray);
    }

    public final String text(JsonObject result, boolean enabled) {
        int length;
        Set<String> setKeySet;
        List list;
        int i;
        Set<String> setKeySet2;
        Intrinsics.checkNotNullParameter(result, "result");
        String string = result.toString();
        if (!enabled || 180 > (length = string.length()) || length >= 2000001) {
            return string;
        }
        if (Intrinsics.areEqual(result.get("ok"), JsonElementKt.JsonPrimitive((Boolean) false))) {
            return string;
        }
        String str = "screen";
        Object obj = result.get("screen");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonObject jsonObject2 = jsonObject == null ? result : jsonObject;
        JsonObject jsonObject3 = jsonObject2;
        if (jsonObject3.containsKey((Object) KEY) || jsonObject3.containsKey((Object) "base") || Intrinsics.areEqual(jsonObject2.get("full"), JsonElementKt.JsonPrimitive((Boolean) false))) {
            return string;
        }
        if (!jsonObject3.containsKey((Object) "snapshotId") && !jsonObject3.containsKey((Object) ScreenFamily.APP_PLACE)) {
            return string;
        }
        Object obj2 = jsonObject2.get("elements");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray == null || jsonArray.size() < 3) {
            return string;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jsonArray.size(); i2 = i) {
            JsonElement jsonElement = jsonArray.get(i2);
            JsonObject jsonObject4 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject4 == null || (setKeySet = jsonObject4.keySet()) == null || (list = CollectionsKt.toList(setKeySet)) == null) {
                return string;
            }
            i = i2 + 1;
            while (i < jsonArray.size()) {
                JsonElement jsonElement2 = jsonArray.get(i);
                JsonObject jsonObject5 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (!Intrinsics.areEqual((jsonObject5 == null || (setKeySet2 = jsonObject5.keySet()) == null) ? null : CollectionsKt.toList(setKeySet2), list)) {
                    break;
                }
                i++;
            }
            ArrayList arrayList2 = arrayList;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            List list2 = list;
            String str2 = str;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("columns", new JsonArray(arrayList3));
            IntRange intRangeUntil = RangesKt.until(i2, i);
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new JsonArray(CollectionsKt.toList(JsonElementKt.getJsonObject(jsonArray.get(((IntIterator) it2).nextInt())).values())));
            }
            jsonObjectBuilder.put("rows", new JsonArray(arrayList4));
            arrayList2.add(jsonObjectBuilder.build());
            str = str2;
        }
        String str3 = str;
        JsonObject jsonObject6 = new JsonObject(MapsKt.plus(MapsKt.minus(jsonObject3, "elements"), TuplesKt.to(KEY, new JsonArray(arrayList))));
        if (jsonObject != null) {
            jsonObject6 = new JsonObject(MapsKt.plus(result, TuplesKt.to(str3, jsonObject6)));
        }
        String string2 = jsonObject6.toString();
        return (((double) string2.length()) > ((double) string.length()) * 0.94d || TokenEstimate.INSTANCE.of(string2) >= TokenEstimate.INSTANCE.of(string)) ? string : string2;
    }
}
