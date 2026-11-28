package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ModelCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¨\u0006\u0006"}, d2 = {"visibleReads", "", "", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelCallerKt {
    public static final Set<String> visibleReads(List<Message> messages) {
        JsonObject jsonObject;
        String contentOrNull;
        Intrinsics.checkNotNullParameter(messages, "messages");
        HashSet hashSet = new HashSet();
        Iterator<Message> it = messages.iterator();
        while (it.hasNext()) {
            for (Part part : it.next().getParts()) {
                if (part instanceof Part.ToolResult) {
                    try {
                        JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(((Part.ToolResult) part).getContent());
                        jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                    } catch (SerializationException unused) {
                    }
                    if (jsonObject != null) {
                        Object obj = jsonObject.get((Object) "screen");
                        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
                        if (jsonObject2 == null) {
                            if (!ScreenElementTable.INSTANCE.hasRows(jsonObject)) {
                                jsonObject = null;
                            }
                            if (jsonObject != null) {
                                jsonObject2 = jsonObject;
                            }
                        }
                        Object obj2 = jsonObject2.get((Object) "snapshotId");
                        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                            hashSet.add(contentOrNull);
                        }
                    }
                }
            }
        }
        return hashSet;
    }
}
