package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ToolDef.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0000\u001a-\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\u0010\n\u001a-\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0000\"\u000e\u0010\u0010\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"str", "Lkotlinx/serialization/json/JsonObject;", "d", "", "enum", "", "int", "min", "", "max", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lkotlinx/serialization/json/JsonObject;", "num", "", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lkotlinx/serialization/json/JsonObject;", "bool", "strArray", "REASON_NOTE", "COORD", "REF", "SNAP", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToolDefKt {
    public static final String COORD = "Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.";
    public static final String REASON_NOTE = "Short note shown to the user as the step label.";
    public static final String REF = "Element ref such as @e3 from the latest read of this screen; must be paired with its snapshotId.";
    public static final String SNAP = "snapshotId of the screen read that produced the ref. A mismatch returns ref_expired.";

    public static /* synthetic */ JsonObject str$default(String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        return str(str, list);
    }

    public static /* synthetic */ JsonObject int$default(String str, Integer num, Integer num2, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        return m7936int(str, num, num2);
    }

    public static /* synthetic */ JsonObject num$default(String str, Double d, Double d2, int i, Object obj) {
        if ((i & 2) != 0) {
            d = null;
        }
        if ((i & 4) != 0) {
            d2 = null;
        }
        return num(str, d, d2);
    }

    public static final JsonObject str(String d, List<String> list) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", d);
        if (list != null) {
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("enum", new JsonArray(arrayList));
        }
        return jsonObjectBuilder.build();
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    public static final JsonObject m7936int(String d, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "integer");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", d);
        if (num != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "minimum", Integer.valueOf(num.intValue()));
        }
        if (num2 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "maximum", Integer.valueOf(num2.intValue()));
        }
        return jsonObjectBuilder.build();
    }

    public static final JsonObject num(String d, Double d2, Double d3) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "number");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", d);
        if (d2 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "minimum", Double.valueOf(d2.doubleValue()));
        }
        if (d3 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "maximum", Double.valueOf(d3.doubleValue()));
        }
        return jsonObjectBuilder.build();
    }

    public static final JsonObject bool(String d) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "boolean");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", d);
        return jsonObjectBuilder.build();
    }

    public static final JsonObject strArray(String d, int i) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", d);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxItems", Integer.valueOf(i));
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "string");
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("items", jsonObjectBuilder2.build());
        return jsonObjectBuilder.build();
    }
}
