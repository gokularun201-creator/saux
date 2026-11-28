package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LegacyEvents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\t2\u0006\u0010\n\u001a\u00020\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/run/record/LegacyEvents;", "", "<init>", "()V", "upgrade", "Lkotlinx/serialization/json/JsonElement;", "e", "str", "", "Lkotlinx/serialization/json/JsonObject;", "k", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacyEvents {
    public static final LegacyEvents INSTANCE = new LegacyEvents();

    private LegacyEvents() {
    }

    public final JsonElement upgrade(JsonElement e) {
        Pair pair;
        Intrinsics.checkNotNullParameter(e, "e");
        ArrayList arrayListEmptyList = null;
        JsonObject jsonObject = e instanceof JsonObject ? (JsonObject) e : null;
        if (jsonObject == null) {
            return e;
        }
        Object obj = jsonObject.get((Object) "type");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (!Intrinsics.areEqual(contentOrNull, "screen_text")) {
            if (!Intrinsics.areEqual(contentOrNull, "screen_saved")) {
                return jsonObject;
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "media");
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "atMs");
            if (jsonElement != null) {
                jsonObjectBuilder.put("atMs", jsonElement);
            }
            JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "screenshotId");
            if (jsonElement2 != null) {
                jsonObjectBuilder.put("mediaId", jsonElement2);
            }
            JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "step");
            if (jsonElement3 != null) {
                jsonObjectBuilder.put("step", jsonElement3);
            }
            JsonElement jsonElement4 = (JsonElement) jsonObject.get((Object) KnowledgeIndex.APP);
            if (jsonElement4 != null) {
                jsonObjectBuilder.put("place", jsonElement4);
            }
            return jsonObjectBuilder.build();
        }
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "observed");
        JsonElement jsonElement5 = (JsonElement) jsonObject.get((Object) "atMs");
        if (jsonElement5 != null) {
            jsonObjectBuilder2.put("atMs", jsonElement5);
        }
        JsonElement jsonElement6 = (JsonElement) jsonObject.get((Object) "step");
        if (jsonElement6 != null) {
            jsonObjectBuilder2.put("step", jsonElement6);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder2, "kind", ObsKind.Read.getWire());
        LegacyEvents legacyEvents = INSTANCE;
        String str = legacyEvents.str(jsonObject, KnowledgeIndex.SITE);
        String str2 = legacyEvents.str(jsonObject, KnowledgeIndex.APP);
        if (str == null || (pair = TuplesKt.to(PlaceKind.Site, str)) == null) {
            pair = str2 != null ? TuplesKt.to(PlaceKind.App, str2) : null;
        }
        if (pair != null) {
            PlaceKind placeKind = (PlaceKind) pair.component1();
            String str3 = (String) pair.component2();
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, "kind", placeKind.getWire());
            JsonElementBuildersKt.put(jsonObjectBuilder3, "name", str3);
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder2.put("place", jsonObjectBuilder3.build());
            JsonElementBuildersKt.put(jsonObjectBuilder2, TaskService.EXTRA_SOURCE, placeKind == PlaceKind.Site ? "web" : "phone");
        }
        Object obj2 = jsonObject.get((Object) "names");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray != null) {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement7 : jsonArray) {
                JsonPrimitive jsonPrimitive2 = jsonElement7 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement7 : null;
                String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                if (contentOrNull2 != null) {
                    arrayList.add(contentOrNull2);
                }
            }
            arrayListEmptyList = arrayList;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        JsonElementBuildersKt.put(jsonObjectBuilder2, "text", CollectionsKt.joinToString$default(arrayListEmptyList, StringUtils.LF, null, null, 0, null, null, 62, null));
        JsonElement jsonElement8 = (JsonElement) jsonObject.get((Object) "inputs");
        if (jsonElement8 != null) {
            jsonObjectBuilder2.put("inputs", jsonElement8);
        }
        JsonElement jsonElement9 = (JsonElement) jsonObject.get((Object) "focused");
        if (jsonElement9 != null) {
            jsonObjectBuilder2.put("focused", jsonElement9);
        }
        return jsonObjectBuilder2.build();
    }

    private final String str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }
}
