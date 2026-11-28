package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AnthropicModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/model/SignedThinking;", "", "<init>", "()V", "signed", "", "endpoint", "signature", "redacted", McpCategory.DATA, "block", "Lkotlinx/serialization/json/JsonObject;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/model/Part$Thinking;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignedThinking {
    public static final SignedThinking INSTANCE = new SignedThinking();

    private SignedThinking() {
    }

    public final JsonObject block(Part.Thinking p, String endpoint) {
        Object objM9749constructorimpl;
        String contentOrNull;
        String contentOrNull2;
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        String opaque = p.getOpaque();
        if (opaque != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(opaque);
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
            if (jsonObject != null) {
                Object obj = jsonObject.get((Object) "endpoint");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, endpoint)) {
                    return null;
                }
                Object obj2 = jsonObject.get((Object) "redacted");
                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                if (jsonPrimitive2 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                    Object obj3 = jsonObject.get((Object) "signature");
                    JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    if (jsonPrimitive3 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null) {
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "thinking");
                        JsonElementBuildersKt.put(jsonObjectBuilder, "thinking", p.getText());
                        JsonElementBuildersKt.put(jsonObjectBuilder, "signature", contentOrNull);
                        return jsonObjectBuilder.build();
                    }
                } else {
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "redacted_thinking");
                    JsonElementBuildersKt.put(jsonObjectBuilder2, McpCategory.DATA, contentOrNull2);
                    return jsonObjectBuilder2.build();
                }
            }
        }
        return null;
    }

    public final String signed(String endpoint, String signature) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(signature, "signature");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "endpoint", endpoint);
        JsonElementBuildersKt.put(jsonObjectBuilder, "signature", signature);
        return jsonObjectBuilder.build().toString();
    }

    public final String redacted(String endpoint, String data) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(data, "data");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "endpoint", endpoint);
        JsonElementBuildersKt.put(jsonObjectBuilder, "redacted", data);
        return jsonObjectBuilder.build().toString();
    }
}
