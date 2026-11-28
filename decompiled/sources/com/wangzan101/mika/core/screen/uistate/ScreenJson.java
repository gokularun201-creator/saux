package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ScreenText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ScreenJson;", "", "<init>", "()V", "elements", "Lkotlin/Pair;", "Lkotlinx/serialization/json/JsonArray;", "", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "maxElements", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenJson {
    public static final ScreenJson INSTANCE = new ScreenJson();

    private ScreenJson() {
    }

    public final Pair<JsonArray, Integer> elements(ScreenSnapshot s, int maxElements) {
        Intrinsics.checkNotNullParameter(s, "s");
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (((UiElement) obj).getMeaningful()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (UiElement uiElement : CollectionsKt.take(arrayList2, maxElements)) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ref", uiElement.getRef());
            JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, uiElement.getRole());
            JsonElementBuildersKt.put(jsonObjectBuilder, "name", uiElement.getName());
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "x", Integer.valueOf(ScreenPortKt.normalize(uiElement.getCenterX(), s.getWidth())));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "y", Integer.valueOf(ScreenPortKt.normalize(uiElement.getCenterY(), s.getHeight())));
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder.put("center", jsonObjectBuilder2.build());
            if (uiElement.getBounds().size() == 4) {
                jsonObjectBuilder.put("size", new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive(Integer.valueOf(uiElement.getBounds().get(2).intValue() - uiElement.getBounds().get(0).intValue())), JsonElementKt.JsonPrimitive(Integer.valueOf(uiElement.getBounds().get(3).intValue() - uiElement.getBounds().get(1).intValue()))})));
            }
            String resourceId = uiElement.getResourceId();
            if (resourceId != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "resourceId", resourceId);
            }
            if (uiElement.getHint()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "hint", (Boolean) true);
            }
            jsonArrayBuilder.add(jsonObjectBuilder.build());
        }
        JsonArray jsonArrayBuild = jsonArrayBuilder.build();
        return TuplesKt.to(jsonArrayBuild, Integer.valueOf(RangesKt.coerceAtLeast(arrayList2.size() - jsonArrayBuild.size(), 0)));
    }
}
