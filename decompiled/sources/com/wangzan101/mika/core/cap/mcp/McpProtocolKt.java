package com.wangzan101.mika.core.cap.mcp;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0000¨\u0006\u0012"}, d2 = {"mcpToolDescriptor", "Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;", "o", "Lkotlinx/serialization/json/JsonObject;", "mcpErrorMessage", "", "error", "Lkotlinx/serialization/json/JsonElement;", "fallback", "mcpResourceDescriptor", "Lcom/wangzan101/mika/core/cap/mcp/McpResourceDescriptor;", "mcpPromptDescriptor", "Lcom/wangzan101/mika/core/cap/mcp/McpPromptDescriptor;", "mcpResourceResult", "Lcom/wangzan101/mika/core/cap/mcp/McpResult;", "result", "mcpPromptResult", "mcpToolResult", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpProtocolKt {
    public static final McpToolDescriptor mcpToolDescriptor(JsonObject o) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o.get("annotations");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        Object obj2 = o.get("name");
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        String str = contentOrNull == null ? "" : contentOrNull;
        Object obj3 = o.get("description");
        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        String str2 = contentOrNull2 == null ? "" : contentOrNull2;
        Object obj4 = o.get("inputSchema");
        JsonObject jsonObject2 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
        if (jsonObject2 == null) {
            jsonObject2 = new JsonObject(MapsKt.emptyMap());
        }
        JsonObject jsonObject3 = jsonObject2;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "readOnlyHint") : null;
        JsonPrimitive jsonPrimitive3 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        Boolean booleanOrNull = jsonPrimitive3 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive3) : null;
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "destructiveHint") : null;
        JsonPrimitive jsonPrimitive4 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        Boolean booleanOrNull2 = jsonPrimitive4 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive4) : null;
        JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "openWorldHint") : null;
        JsonPrimitive jsonPrimitive5 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        McpAnnotations mcpAnnotations = new McpAnnotations(booleanOrNull, booleanOrNull2, jsonPrimitive5 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive5) : null);
        Object obj5 = o.get("estimatedCostUnits");
        JsonPrimitive jsonPrimitive6 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
        return new McpToolDescriptor(str, str2, jsonObject3, mcpAnnotations, (jsonPrimitive6 == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive6)) == null) ? 0L : longOrNull.longValue());
    }

    public static /* synthetic */ String mcpErrorMessage$default(JsonElement jsonElement, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "JSON-RPC error";
        }
        return mcpErrorMessage(jsonElement, str);
    }

    public static final String mcpErrorMessage(JsonElement jsonElement, String fallback) {
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject == null || (jsonElement2 = (JsonElement) jsonObject.get((Object) "message")) == null) {
            return fallback;
        }
        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        return contentOrNull == null ? fallback : contentOrNull;
    }

    public static final McpResourceDescriptor mcpResourceDescriptor(JsonObject o) {
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o.get("uri");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        Object obj2 = o.get("name");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        if (contentOrNull2 == null) {
            contentOrNull2 = "";
        }
        Object obj3 = o.get("description");
        JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
        String str = contentOrNull3 != null ? contentOrNull3 : "";
        Object obj4 = o.get("mimeType");
        JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        return new McpResourceDescriptor(contentOrNull, contentOrNull2, str, jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null);
    }

    public static final McpPromptDescriptor mcpPromptDescriptor(JsonObject o) {
        McpPromptArgument mcpPromptArgument;
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o.get("name");
        ArrayList arrayListEmptyList = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        Object obj2 = o.get("description");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        if (contentOrNull2 == null) {
            contentOrNull2 = "";
        }
        Object obj3 = o.get("arguments");
        JsonArray jsonArray = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        if (jsonArray != null) {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null) {
                    Object obj4 = jsonObject.get((Object) "name");
                    JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                    if (contentOrNull3 == null) {
                        contentOrNull3 = "";
                    }
                    Object obj5 = jsonObject.get((Object) "description");
                    JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                    String contentOrNull4 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                    if (contentOrNull4 == null) {
                        contentOrNull4 = "";
                    }
                    Object obj6 = jsonObject.get((Object) "required");
                    JsonPrimitive jsonPrimitive5 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                    mcpPromptArgument = new McpPromptArgument(contentOrNull3, contentOrNull4, jsonPrimitive5 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive5), (Object) true) : false);
                } else {
                    mcpPromptArgument = null;
                }
                if (mcpPromptArgument != null) {
                    arrayList.add(mcpPromptArgument);
                }
            }
            arrayListEmptyList = arrayList;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        return new McpPromptDescriptor(contentOrNull, contentOrNull2, arrayListEmptyList);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public static final McpResult mcpResourceResult(JsonObject result) {
        String contentOrNull;
        String contentOrNull2;
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = result.get("contents");
        String strJoinToString$default = null;
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject == null) {
                    contentOrNull = null;
                } else {
                    Object obj2 = jsonObject.get((Object) "text");
                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                    if (contentOrNull == null) {
                        Object obj3 = jsonObject.get((Object) "mimeType");
                        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        if (jsonPrimitive2 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                            contentOrNull2 = "application/octet-stream";
                        }
                        Object obj4 = jsonObject.get((Object) "blob");
                        JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                        String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                        if (contentOrNull3 != null) {
                            contentOrNull = "[blob: " + contentOrNull2 + ", " + contentOrNull3.length() + " base64 chars]";
                        } else {
                            Object obj5 = jsonObject.get((Object) "uri");
                            JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                            if (jsonPrimitive4 != null) {
                                contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive4);
                            } else {
                                contentOrNull = null;
                            }
                        }
                    }
                }
                if (contentOrNull != null) {
                    arrayList.add(contentOrNull);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
        }
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        String string = strJoinToString$default;
        if (string.length() == 0) {
            string = result.toString();
        }
        return new McpResult(string, false, 0L, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    public static final McpResult mcpPromptResult(JsonObject result) {
        String strJoinToString$default;
        String contentOrNull;
        String contentOrNull2;
        String str;
        String contentOrNull3;
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = result.get("description");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull4 = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (contentOrNull4 == null) {
            contentOrNull4 = "";
        }
        Object obj2 = result.get("messages");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray != null) {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject == null) {
                    str = null;
                } else {
                    Object obj3 = jsonObject.get((Object) InterfacesKt.DESCRIBED_ROLE);
                    JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    if (jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                        contentOrNull = "message";
                    }
                    Object obj4 = jsonObject.get((Object) "content");
                    JsonObject jsonObject2 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                    if (jsonObject2 == null) {
                        str = null;
                    } else {
                        Object obj5 = jsonObject2.get((Object) "type");
                        JsonPrimitive jsonPrimitive3 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                        String contentOrNull5 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                        if (contentOrNull5 == null) {
                            str = null;
                        } else {
                            int iHashCode = contentOrNull5.hashCode();
                            if (iHashCode != -341064690) {
                                if (iHashCode != 3556653) {
                                    if (iHashCode == 100313435 && contentOrNull5.equals("image")) {
                                        Object obj6 = jsonObject2.get((Object) "mimeType");
                                        JsonPrimitive jsonPrimitive4 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                                        if (jsonPrimitive4 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null) {
                                            contentOrNull3 = "";
                                        }
                                        str = contentOrNull + ": [image: " + contentOrNull3 + "]";
                                    } else {
                                        str = null;
                                    }
                                } else if (contentOrNull5.equals("text")) {
                                    Object obj7 = jsonObject2.get((Object) "text");
                                    JsonPrimitive jsonPrimitive5 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                                    String contentOrNull6 = jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null;
                                    if (contentOrNull6 == null) {
                                        contentOrNull6 = "";
                                    }
                                    str = contentOrNull + ": " + contentOrNull6;
                                } else {
                                    str = null;
                                }
                            } else if (contentOrNull5.equals("resource")) {
                                Object obj8 = jsonObject2.get((Object) "resource");
                                JsonObject jsonObject3 = obj8 instanceof JsonObject ? (JsonObject) obj8 : null;
                                JsonElement jsonElement2 = jsonObject3 != null ? (JsonElement) jsonObject3.get((Object) "text") : null;
                                JsonPrimitive jsonPrimitive6 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                                if (jsonPrimitive6 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive6)) == null) {
                                    JsonElement jsonElement3 = jsonObject3 != null ? (JsonElement) jsonObject3.get((Object) "uri") : null;
                                    JsonPrimitive jsonPrimitive7 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                                    contentOrNull2 = jsonPrimitive7 != null ? JsonElementKt.getContentOrNull(jsonPrimitive7) : null;
                                    if (contentOrNull2 == null) {
                                        contentOrNull2 = "";
                                    }
                                }
                                str = contentOrNull + ": " + contentOrNull2;
                            } else {
                                str = null;
                            }
                        }
                    }
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        String str2 = strJoinToString$default != null ? strJoinToString$default : "";
        String[] strArr = new String[2];
        if (StringsKt.isBlank(contentOrNull4)) {
            contentOrNull4 = null;
        }
        strArr[0] = contentOrNull4;
        strArr[1] = StringsKt.isBlank(str2) ? null : str2;
        return new McpResult(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null), false, 0L, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:96:0x015e A[PHI: r1
  0x015e: PHI (r1v16 java.lang.String) = (r1v7 java.lang.String), (r1v9 java.lang.String) binds: [B:95:0x015c, B:100:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    public static final McpResult mcpToolResult(JsonObject result) {
        String string;
        String str;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        Long longOrNull;
        String contentOrNull;
        String contentOrNull2;
        String contentOrNull3;
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = result.get("isError");
        JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        boolean zAreEqual = jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) true) : false;
        Object obj2 = result.get("content");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray != null) {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement2 : jsonArray) {
                JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (jsonObject == null) {
                    contentOrNull = null;
                } else {
                    Object obj3 = jsonObject.get((Object) "type");
                    JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    String contentOrNull4 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                    if (contentOrNull4 == null) {
                        contentOrNull = null;
                    } else {
                        int iHashCode = contentOrNull4.hashCode();
                        if (iHashCode != -341064690) {
                            if (iHashCode != 3556653) {
                                if (iHashCode == 100313435 && contentOrNull4.equals("image")) {
                                    Object obj4 = jsonObject.get((Object) "mimeType");
                                    JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                    if (jsonPrimitive4 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null || (contentOrNull = "[image: " + contentOrNull3 + "]") == null) {
                                        contentOrNull = "[image]";
                                    }
                                } else {
                                    contentOrNull = null;
                                }
                            } else if (contentOrNull4.equals("text")) {
                                Object obj5 = jsonObject.get((Object) "text");
                                JsonPrimitive jsonPrimitive5 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                                if (jsonPrimitive5 != null) {
                                    contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive5);
                                } else {
                                    contentOrNull = null;
                                }
                            } else {
                                contentOrNull = null;
                            }
                        } else if (contentOrNull4.equals("resource")) {
                            Object obj6 = jsonObject.get((Object) "resource");
                            JsonObject jsonObject2 = obj6 instanceof JsonObject ? (JsonObject) obj6 : null;
                            JsonElement jsonElement3 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "text") : null;
                            JsonPrimitive jsonPrimitive6 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                            if (jsonPrimitive6 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive6)) == null) {
                                JsonElement jsonElement4 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "uri") : null;
                                JsonPrimitive jsonPrimitive7 = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
                                if (jsonPrimitive7 != null) {
                                    contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive7);
                                } else {
                                    contentOrNull = null;
                                }
                            } else {
                                contentOrNull = contentOrNull2;
                            }
                        } else {
                            contentOrNull = null;
                        }
                    }
                }
                if (contentOrNull != null) {
                    arrayList.add(contentOrNull);
                }
            }
            string = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        JsonElement jsonElement5 = (JsonElement) result.get("structuredContent");
        if (string.length() <= 0) {
            string = jsonElement5 != null ? jsonElement5.toString() : null;
            str = string != null ? string : "";
        }
        Object obj7 = result.get("_meta");
        JsonObject jsonObject3 = obj7 instanceof JsonObject ? (JsonObject) obj7 : null;
        return new McpResult(str, zAreEqual, (jsonObject3 == null || (jsonElement = (JsonElement) jsonObject3.get((Object) "costUnits")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) ? 0L : longOrNull.longValue());
    }
}
