package com.wangzan101.mika.core.tool;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: CallJson.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"parseArgs", "Lkotlinx/serialization/json/JsonObject;", "json", "", "placeOf", "Lcom/wangzan101/mika/core/screen/observation/Place;", "content", "SITE_RESULT_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "placeAfter", "verb", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallJsonKt {
    private static final Set<Verb> SITE_RESULT_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Navigate, Verb.ReadPage});

    public static final JsonObject parseArgs(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Json.Companion companion = Json.INSTANCE;
            String str = json;
            if (StringsKt.isBlank(str)) {
                str = "{}";
            }
            JsonElement toJsonElement = companion.parseToJsonElement(str);
            JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            return jsonObject == null ? new JsonObject(MapsKt.emptyMap()) : jsonObject;
        } catch (SerializationException unused) {
            return new JsonObject(MapsKt.emptyMap());
        }
    }

    public static final Place placeOf(JsonObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Object obj = content.get("screen");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        String strPlaceOf$f = placeOf$f(content, ScreenFamily.APP_PLACE);
        if (strPlaceOf$f == null) {
            strPlaceOf$f = placeOf$f(jsonObject, ScreenFamily.APP_PLACE);
        }
        if (strPlaceOf$f != null) {
            return Place.INSTANCE.app(strPlaceOf$f);
        }
        String strPlaceOf$f2 = placeOf$f(content, ScreenFamily.SITE_PLACE);
        if (strPlaceOf$f2 == null) {
            strPlaceOf$f2 = placeOf$f(jsonObject, ScreenFamily.SITE_PLACE);
        }
        if (strPlaceOf$f2 != null) {
            return Place.INSTANCE.site(strPlaceOf$f2);
        }
        return null;
    }

    private static final String placeOf$f(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public static final Place placeAfter(Verb verb, JsonObject content) {
        String contentOrNull;
        String strOf;
        Intrinsics.checkNotNullParameter(content, "content");
        Place placePlaceOf = placeOf(content);
        if (placePlaceOf != null) {
            return placePlaceOf;
        }
        if (!CollectionsKt.contains(SITE_RESULT_VERBS, verb) || !Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return null;
        }
        Object obj = content.get(ImagesContract.URL);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (strOf = UrlHost.INSTANCE.of(contentOrNull)) == null) {
            return null;
        }
        return Place.INSTANCE.site(strOf);
    }
}
