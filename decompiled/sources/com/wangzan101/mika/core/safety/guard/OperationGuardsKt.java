package com.wangzan101.mika.core.safety.guard;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OperationGuards.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010\u0006\u001a\u0016\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"stable", "", "e", "Lkotlinx/serialization/json/JsonElement;", "num", "", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Double;", "SWIPE_KEYS", "", "actionSignature", "tool", "args", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OperationGuardsKt {
    private static final List<String> SWIPE_KEYS = CollectionsKt.listOf((Object[]) new String[]{"startX", "startY", "endX", "endY"});

    /* JADX WARN: Multi-variable type inference failed */
    private static final String stable(final JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            return CollectionsKt.joinToString$default(CollectionsKt.sorted(((JsonObject) jsonElement).keySet()), ",", "{", "}", 0, null, new Function1() { // from class: com.wangzan101.mika.core.safety.guard.OperationGuardsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OperationGuardsKt.stable$lambda$0(jsonElement, (String) obj);
                }
            }, 24, null);
        }
        return jsonElement instanceof JsonArray ? CollectionsKt.joinToString$default((Iterable) jsonElement, ",", "[", "]", 0, null, new Function1() { // from class: com.wangzan101.mika.core.safety.guard.OperationGuardsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OperationGuardsKt.stable$lambda$1((JsonElement) obj);
            }
        }, 24, null) : jsonElement.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence stable$lambda$0(JsonElement jsonElement, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        JsonPrimitive JsonPrimitive = JsonElementKt.JsonPrimitive(it);
        Object obj = ((JsonObject) jsonElement).get((Object) it);
        Intrinsics.checkNotNull(obj);
        return JsonPrimitive + ":" + stable((JsonElement) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence stable$lambda$1(JsonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return stable(it);
    }

    private static final Double num(JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getDoubleOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:25:0x0100  */
    /* JADX WARN: Code duplicated, block: B:26:0x0103  */
    /* JADX WARN: Code duplicated, block: B:28:0x0107  */
    /* JADX WARN: Code duplicated, block: B:31:0x010e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0111  */
    /* JADX WARN: Code duplicated, block: B:36:0x012e A[LOOP:1: B:34:0x0128->B:36:0x012e, LOOP_END] */
    public static final String actionSignature(String tool, JsonObject args) {
        double dDoubleValue;
        double dDoubleValue2;
        boolean z;
        String str;
        String str2;
        Iterator<T> it;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Map mutableMap = MapsKt.toMutableMap(args);
        mutableMap.remove(HelperHandoff.KEY_REASON);
        Double dNum = num((JsonElement) mutableMap.get("x"));
        Double dNum2 = num((JsonElement) mutableMap.get("y"));
        if (dNum != null && dNum2 != null) {
            double d = 50;
            mutableMap.put("x", JsonElementKt.JsonPrimitive(Long.valueOf((long) Math.floor(dNum.doubleValue() / d))));
            mutableMap.put("y", JsonElementKt.JsonPrimitive(Long.valueOf((long) Math.floor(dNum2.doubleValue() / d))));
        }
        List<String> list = SWIPE_KEYS;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(num((JsonElement) mutableMap.get((String) it2.next())));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
            Object obj = arrayList2.get(2);
            Intrinsics.checkNotNull(obj);
            double dDoubleValue3 = ((Number) obj).doubleValue();
            Object obj2 = arrayList2.get(0);
            Intrinsics.checkNotNull(obj2);
            dDoubleValue = dDoubleValue3 - ((Number) obj2).doubleValue();
            Object obj3 = arrayList2.get(3);
            Intrinsics.checkNotNull(obj3);
            double dDoubleValue4 = ((Number) obj3).doubleValue();
            Object obj4 = arrayList2.get(1);
            Intrinsics.checkNotNull(obj4);
            dDoubleValue2 = dDoubleValue4 - ((Number) obj4).doubleValue();
            if (Math.abs(dDoubleValue2) >= Math.abs(dDoubleValue)) {
            }
            if (z) {
                str = ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
            } else {
                str = "H";
            }
            if (z) {
                dDoubleValue = dDoubleValue2;
            }
            if (dDoubleValue < 0.0d) {
                str2 = "-";
            } else {
                str2 = "+";
            }
            mutableMap.put("swipeDirection", JsonElementKt.JsonPrimitive(str.concat(str2)));
            it = SWIPE_KEYS.iterator();
            while (it.hasNext()) {
                mutableMap.remove((String) it.next());
            }
        } else {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                if (((Double) it3.next()) != null) {
                }
            }
            Object obj5 = arrayList2.get(2);
            Intrinsics.checkNotNull(obj5);
            double dDoubleValue5 = ((Number) obj5).doubleValue();
            Object obj6 = arrayList2.get(0);
            Intrinsics.checkNotNull(obj6);
            dDoubleValue = dDoubleValue5 - ((Number) obj6).doubleValue();
            Object obj7 = arrayList2.get(3);
            Intrinsics.checkNotNull(obj7);
            double dDoubleValue6 = ((Number) obj7).doubleValue();
            Object obj8 = arrayList2.get(1);
            Intrinsics.checkNotNull(obj8);
            dDoubleValue2 = dDoubleValue6 - ((Number) obj8).doubleValue();
            z = Math.abs(dDoubleValue2) >= Math.abs(dDoubleValue);
            if (z) {
                str = ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
            } else {
                str = "H";
            }
            if (z) {
                dDoubleValue = dDoubleValue2;
            }
            if (dDoubleValue < 0.0d) {
                str2 = "-";
            } else {
                str2 = "+";
            }
            mutableMap.put("swipeDirection", JsonElementKt.JsonPrimitive(str.concat(str2)));
            it = SWIPE_KEYS.iterator();
            while (it.hasNext()) {
                mutableMap.remove((String) it.next());
            }
        }
        return tool + "|" + stable(new JsonObject(mutableMap));
    }
}
