package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.WebInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PageTree.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u001f\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010\u0019J\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u0007*\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\u0016\u0010 \u001a\u00020!*\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageTree;", "", "<init>", "()V", "parse", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "json", "", "viewportW", "", "viewportH", "snapshotId", "info", "Lcom/wangzan101/mika/core/screen/uistate/WebInfo;", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "n", "o", "Lkotlinx/serialization/json/JsonObject;", "scale", "", "w", "h", "px", "css", "(Ljava/lang/Double;D)I", "PX_LIMIT", "MAX_SHORTCUTS", "num", "key", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Double;", "str", "flag", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageTree {
    public static final PageTree INSTANCE = new PageTree();
    private static final int MAX_SHORTCUTS = 8;
    private static final double PX_LIMIT = 1000000.0d;

    private PageTree() {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    public final ScreenSnapshot parse(String json, int viewportW, int viewportH, String snapshotId, WebInfo info) {
        Object objM9749constructorimpl;
        Double dNum;
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            Result.Companion companion = Result.INSTANCE;
            PageTree pageTree = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(json);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
        Double dNum2 = num(jsonObject, "vw");
        if (dNum2 == null || dNum2.doubleValue() <= 0.0d) {
            dNum2 = null;
        }
        if (dNum2 != null) {
            dNum2.doubleValue();
            if (viewportW <= 0) {
                dNum2 = null;
            }
            if (dNum2 != null) {
                dDoubleValue = ((double) viewportW) / dNum2.doubleValue();
            } else {
                dNum = num(jsonObject, "dpr");
                if (dNum != null || dNum.doubleValue() <= 0.0d) {
                    dNum = null;
                }
                if (dNum != null) {
                    dDoubleValue = dNum.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
            }
        } else {
            dNum = num(jsonObject, "dpr");
            if (dNum != null) {
                dNum = null;
            } else {
                dNum = null;
            }
            if (dNum != null) {
                dDoubleValue = dNum.doubleValue();
            } else {
                dDoubleValue = 1.0d;
            }
        }
        double d = dDoubleValue;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("els") : null;
        JsonArray jsonArrayEmptyList = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArrayEmptyList == null) {
            jsonArrayEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : jsonArrayEmptyList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement2 = (JsonElement) obj;
            JsonObject jsonObject2 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            UiElement uiElementElement = jsonObject2 != null ? INSTANCE.element(i2, jsonObject2, d, viewportW, viewportH) : null;
            if (uiElementElement != null) {
                arrayList.add(uiElementElement);
            }
            i = i2;
        }
        return new ScreenSnapshot(snapshotId, null, arrayList, viewportW, viewportH, false, false, false, WebInfo.copy$default(info, null, null, null, null, flag(jsonObject, "trunc"), 0, null, 111, null), null, null, null, null, 7904, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r24v2 */
    private final UiElement element(int n, JsonObject o, double scale, int w, int h) {
        String str;
        String str2;
        Object objTake;
        List listSplit$default;
        int iPx = px(num(o, "x"), scale);
        int iPx2 = px(num(o, "y"), scale);
        Double dNum = num(o, "x");
        double dDoubleValue = dNum != null ? dNum.doubleValue() : 0.0d;
        Double dNum2 = num(o, "w");
        int iPx3 = px(Double.valueOf(dDoubleValue + (dNum2 != null ? dNum2.doubleValue() : 0.0d)), scale);
        Double dNum3 = num(o, "y");
        double dDoubleValue2 = dNum3 != null ? dNum3.doubleValue() : 0.0d;
        Double dNum4 = num(o, "h");
        int iPx4 = px(Double.valueOf(dDoubleValue2 + (dNum4 != null ? dNum4.doubleValue() : 0.0d)), scale);
        String str3 = str(o, "id");
        if (str3 == null || StringsKt.isBlank(str3)) {
            str3 = null;
        }
        String str4 = "@e" + n;
        String str5 = str(o, "r");
        if (str5 == null) {
            str5 = "text";
        }
        String str6 = str5;
        String str7 = str(o, "n");
        if (str7 == null) {
            str7 = "";
        }
        String str8 = str7;
        int iCoerceIn = RangesKt.coerceIn((iPx + iPx3) / 2, 0, Math.max(0, w - 1));
        int iCoerceIn2 = RangesKt.coerceIn((iPx2 + iPx4) / 2, 0, Math.max(0, h - 1));
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(iPx, w)), Integer.valueOf(ScreenPortKt.normalize(iPx2, h)), Integer.valueOf(ScreenPortKt.normalize(iPx3, w)), Integer.valueOf(ScreenPortKt.normalize(iPx4, h))});
        if (str3 != null) {
            str = null;
            if (!StringsKt.startsWith$default(str3, "#", false, 2, (Object) null)) {
                str3 = "#" + str3;
            }
            str2 = str3;
        } else {
            str = null;
            str2 = null;
        }
        boolean zFlag = flag(o, "c");
        boolean zFlag2 = flag(o, "e");
        boolean zFlag3 = flag(o, "s");
        boolean zFlag4 = flag(o, "ph");
        boolean zFlag5 = flag(o, "f");
        boolean zFlag6 = flag(o, "pw");
        String str9 = str(o, "ph");
        String str10 = (str9 == null || StringsKt.isBlank(str9)) ? str : str9;
        boolean zFlag7 = flag(o, "sr");
        String str11 = str(o, "k");
        if (str11 == null || (listSplit$default = StringsKt.split$default((CharSequence) str11, new char[]{' '}, false, 0, 6, (Object) null)) == null) {
            objTake = str;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            objTake = CollectionsKt.take(arrayList, 8);
        }
        return new UiElement(str4, str6, str8, iCoerceIn, iCoerceIn2, listListOf, str2, zFlag, zFlag2, zFlag3, zFlag4, zFlag5, objTake == null ? CollectionsKt.emptyList() : objTake, zFlag6, str10, zFlag7, null, 65536, null);
    }

    private final int px(Double css, double scale) {
        return MathKt.roundToInt(RangesKt.coerceIn((css != null ? css.doubleValue() : 0.0d) * scale, -1000000.0d, PX_LIMIT));
    }

    private final Double num(JsonObject jsonObject, String str) {
        Double doubleOrNull;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null) {
            return null;
        }
        double dDoubleValue = doubleOrNull.doubleValue();
        return Double.valueOf(Math.abs(dDoubleValue) <= Double.MAX_VALUE ? RangesKt.coerceIn(dDoubleValue, -1000000.0d, PX_LIMIT) : 0.0d);
    }

    private final String str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    private final boolean flag(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return false;
        }
        Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive);
        if (booleanOrNull != null) {
            return booleanOrNull.booleanValue();
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
        return (intOrNull != null ? intOrNull.intValue() : 0) != 0;
    }
}
