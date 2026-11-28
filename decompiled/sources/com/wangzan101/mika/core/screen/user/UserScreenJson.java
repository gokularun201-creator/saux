package com.wangzan101.mika.core.screen.user;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: UserScreenText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/screen/user/UserScreenJson;", "", "<init>", "()V", "encode", "", "s", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", "decode", "text", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenJson {
    public static final UserScreenJson INSTANCE = new UserScreenJson();

    private UserScreenJson() {
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    public final UserScreen decode(String text) {
        Object objM9749constructorimpl;
        Long longOrNull;
        String contentOrNull;
        ScreenLine screenLine;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = Result.INSTANCE;
            UserScreenJson userScreenJson = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(text);
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            JsonObject jsonObject = (JsonObject) toJsonElement;
            String strDecode$lambda$6$str = decode$lambda$6$str(jsonObject, "id");
            if (strDecode$lambda$6$str == null) {
                return null;
            }
            Object obj = jsonObject.get((Object) "takenAt");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) {
                return null;
            }
            long jLongValue = longOrNull.longValue();
            String strDecode$lambda$6$str2 = decode$lambda$6$str(jsonObject, MainScreenWatch.KEY_PACKAGE);
            String strDecode$lambda$6$str3 = decode$lambda$6$str(jsonObject, "label");
            Object obj2 = jsonObject.get((Object) "blocked");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            boolean zAreEqual = jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) true) : false;
            Object obj3 = jsonObject.get((Object) "lines");
            Iterable<JsonElement> iterableEmptyList = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : iterableEmptyList) {
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject2 == null) {
                    screenLine = null;
                } else {
                    Object obj4 = jsonObject2.get((Object) "t");
                    JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    if (jsonPrimitive3 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                        screenLine = null;
                    } else {
                        Object obj5 = jsonObject2.get((Object) "x");
                        JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                        int iIntValue = (jsonPrimitive4 == null || (intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive4)) == null) ? 0 : intOrNull2.intValue();
                        Object obj6 = jsonObject2.get((Object) "y");
                        JsonPrimitive jsonPrimitive5 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                        screenLine = new ScreenLine(contentOrNull, iIntValue, (jsonPrimitive5 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive5)) == null) ? 0 : intOrNull.intValue());
                    }
                }
                if (screenLine != null) {
                    arrayList.add(screenLine);
                }
            }
            ArrayList arrayList2 = arrayList;
            Object obj7 = jsonObject.get((Object) OptionalModuleUtils.OCR);
            JsonPrimitive jsonPrimitive6 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
            objM9749constructorimpl = Result.m9749constructorimpl(new UserScreen(strDecode$lambda$6$str, jLongValue, strDecode$lambda$6$str2, strDecode$lambda$6$str3, zAreEqual, arrayList2, jsonPrimitive6 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive6), (Object) true) : false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (UserScreen) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private static final String decode$lambda$6$str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public final String encode(UserScreen s) {
        Intrinsics.checkNotNullParameter(s, "s");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "id", s.getId());
        JsonElementBuildersKt.put(jsonObjectBuilder, "takenAt", Long.valueOf(s.getTakenAt()));
        String packageName = s.getPackageName();
        if (packageName != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, packageName);
        }
        String appLabel = s.getAppLabel();
        if (appLabel != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "label", appLabel);
        }
        if (s.getBlocked()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "blocked", (Boolean) true);
        }
        if (s.getFromOcr()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, OptionalModuleUtils.OCR, (Boolean) true);
        }
        List<ScreenLine> lines = s.getLines();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(lines, 10));
        for (ScreenLine screenLine : lines) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "t", screenLine.getText());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "x", Integer.valueOf(screenLine.getX()));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "y", Integer.valueOf(screenLine.getY()));
            arrayList.add(jsonObjectBuilder2.build());
        }
        jsonObjectBuilder.put("lines", new JsonArray(arrayList));
        return jsonObjectBuilder.build().toString();
    }
}
