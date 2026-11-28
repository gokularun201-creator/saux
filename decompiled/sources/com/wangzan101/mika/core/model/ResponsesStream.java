package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.VolcRealtimeProtocol;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.calls.PhoneCallPortKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ResponsesModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012$\u0010\u0006\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u001bJ\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0006\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000ej\u0002`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/model/ResponsesStream;", "", "onText", "Lkotlin/Function1;", "", "", "errorOf", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/model/ModelError;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "json", "Lkotlinx/serialization/json/Json;", "visible", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "items", "", "Lkotlinx/serialization/json/JsonObject;", "final", "incomplete", "", "accept", McpCategory.DATA, "failure", "e", "fromBody", "Lcom/wangzan101/mika/core/model/ModelReply;", "text", RunFacts.LEGACY_FINISH, "usageOf", "Lcom/wangzan101/mika/core/model/Usage;", "el", "Lkotlinx/serialization/json/JsonElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ResponsesStream {
    private final Function3<String, String, String, ModelError> errorOf;
    private JsonObject final;
    private boolean incomplete;
    private final List<JsonObject> items;
    private final Json json;
    private final Function1<String, Unit> onText;
    private final StringBuilder visible;

    /* JADX WARN: Multi-variable type inference failed */
    public ResponsesStream(Function1<? super String, Unit> onText, Function3<? super String, ? super String, ? super String, ? extends ModelError> errorOf) {
        Intrinsics.checkNotNullParameter(onText, "onText");
        Intrinsics.checkNotNullParameter(errorOf, "errorOf");
        this.onText = onText;
        this.errorOf = errorOf;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesStream$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesStream.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.visible = new StringBuilder();
        this.items = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean accept(String data) throws ModelError {
        JsonObject jsonObject;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(data, OpenAiCompatModel.STREAM_DONE)) {
            return false;
        }
        try {
            JsonElement toJsonElement = this.json.parseToJsonElement(data);
            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (Exception unused) {
        }
        if (jsonObject == null) {
            throw new ModelError.BadResponse("流式响应不是合法 JSON", null, 2, null);
        }
        String str2 = ResponsesModelKt.str(jsonObject, "type");
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1737091636:
                    if (str2.equals("response.output_item.done")) {
                        Object obj = jsonObject.get("item");
                        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
                        if (jsonObject2 != null) {
                            this.items.add(jsonObject2);
                        }
                    }
                    break;
                case -975974101:
                    if (str2.equals("response.incomplete")) {
                        Object obj2 = jsonObject.get("response");
                        JsonObject jsonObject3 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                        if (jsonObject3 == null) {
                            jsonObject3 = new JsonObject(MapsKt.emptyMap());
                        }
                        this.final = jsonObject3;
                        this.incomplete = true;
                    }
                    break;
                case -183760246:
                    if (str2.equals("response.failed")) {
                        Object obj3 = jsonObject.get("response");
                        JsonObject jsonObject4 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                        JsonElement jsonElement = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "error") : null;
                        throw failure(jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null);
                    }
                    break;
                case 96784904:
                    if (str2.equals("error")) {
                        Object obj4 = jsonObject.get("error");
                        JsonObject jsonObject5 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                        if (jsonObject5 != null) {
                            jsonObject = jsonObject5;
                        }
                        throw failure(jsonObject);
                    }
                    break;
                case 814923998:
                    if (str2.equals("response.completed")) {
                        Object obj5 = jsonObject.get("response");
                        JsonObject jsonObject6 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
                        if (jsonObject6 == null) {
                            jsonObject6 = new JsonObject(MapsKt.emptyMap());
                        }
                        this.final = jsonObject6;
                    }
                    break;
                case 1836015944:
                    if (str2.equals(VolcRealtimeProtocol.TEXT_DELTA) && (str = ResponsesModelKt.str(jsonObject, "delta")) != null) {
                        String str3 = str.length() > 0 ? str : null;
                        if (str3 != null) {
                            this.visible.append(str3);
                            Function1<String, Unit> function1 = this.onText;
                            String string = this.visible.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            function1.invoke(string);
                        }
                    }
                    break;
            }
        }
        return this.final != null;
    }

    private final ModelError failure(JsonObject e) {
        String str = e != null ? ResponsesModelKt.str(e, "code") : null;
        String str2 = e != null ? ResponsesModelKt.str(e, "message") : null;
        if (str2 == null) {
            str2 = "";
        }
        ModelError modelErrorInvoke = this.errorOf.invoke(str, str2, e != null ? ResponsesModelKt.str(e, "param") : null);
        return modelErrorInvoke == null ? new ModelError.BadResponse(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str, StringsKt.take(str2, 200)}), StringUtils.SPACE, null, null, 0, null, null, 62, null), null, 2, null) : modelErrorInvoke;
    }

    public final ModelReply fromBody(String text) throws ModelError {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            JsonElement toJsonElement = this.json.parseToJsonElement(text);
            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (Exception unused) {
        }
        if (jsonObject == null) {
            throw new ModelError.BadResponse("返回内容不是合法 JSON", null, 2, null);
        }
        Object obj = jsonObject.get((Object) "error");
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 != null) {
            throw failure(jsonObject2);
        }
        this.final = jsonObject;
        this.incomplete = Intrinsics.areEqual(ResponsesModelKt.str(jsonObject, NotificationCompat.CATEGORY_STATUS), "incomplete");
        return finish();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    public final ModelReply finish() throws ModelError.ContentRefused, ModelError.StreamCut, ModelError.BadResponse {
        StopReason stopReason;
        String str;
        String str2;
        ArrayList arrayList;
        JsonObject jsonObject = this.final;
        if (jsonObject == null) {
            throw new ModelError.StreamCut();
        }
        List<JsonObject> listEmptyList = this.items;
        if (listEmptyList.isEmpty()) {
            Object obj = jsonObject.get((Object) "output");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArray != null) {
                ArrayList arrayList2 = new ArrayList();
                for (JsonElement jsonElement : jsonArray) {
                    if (jsonElement instanceof JsonObject) {
                        arrayList2.add(jsonElement);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            listEmptyList = arrayList == null ? CollectionsKt.emptyList() : arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList4 = new ArrayList();
        boolean z = false;
        for (JsonObject jsonObject2 : listEmptyList) {
            String str3 = ResponsesModelKt.str(jsonObject2, "type");
            if (str3 != null) {
                int iHashCode = str3.hashCode();
                if (iHashCode != -669405410) {
                    if (iHashCode != 954925063) {
                        if (iHashCode == 2053138021 && str3.equals("function_call")) {
                            String str4 = ResponsesModelKt.str(jsonObject2, PhoneCallPortKt.CALL_ID_FIELD);
                            if (str4 != null) {
                                String str5 = ResponsesModelKt.str(jsonObject2, "name");
                                if (str5 == null) {
                                    throw new ModelError.BadResponse("工具调用缺少名称", null, 2, null);
                                }
                                ArrayList arrayList5 = arrayList4;
                                String str6 = ResponsesModelKt.str(jsonObject2, "arguments");
                                if (str6 != null) {
                                    String str7 = str6;
                                    if (str7.length() == 0) {
                                        str7 = null;
                                    }
                                    str = str7;
                                    if (str == null) {
                                        str = "{}";
                                    }
                                } else {
                                    str = "{}";
                                }
                                arrayList5.add(new Part.ToolCall(str4, str5, str, (String) null, 8, (DefaultConstructorMarker) null));
                            } else {
                                throw new ModelError.BadResponse("工具调用缺少编号", null, 2, null);
                            }
                        }
                    } else if (str3.equals("message")) {
                        Object obj2 = jsonObject2.get((Object) "content");
                        JsonArray jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                        if (jsonArray2 != null) {
                            for (JsonElement jsonElement2 : jsonArray2) {
                                JsonObject jsonObject3 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                                if (jsonObject3 != null) {
                                    String str8 = ResponsesModelKt.str(jsonObject3, "type");
                                    if (Intrinsics.areEqual(str8, "output_text")) {
                                        String str9 = ResponsesModelKt.str(jsonObject3, "text");
                                        if (str9 != null) {
                                            sb2.append(str9);
                                        }
                                    } else if (Intrinsics.areEqual(str8, "refusal")) {
                                        z = true;
                                    }
                                }
                            }
                        }
                    }
                } else if (str3.equals("reasoning")) {
                    Object obj3 = jsonObject2.get((Object) ShellService.KEY_COPY_SUMMARY);
                    JsonArray jsonArray3 = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
                    if (jsonArray3 != null) {
                        for (JsonElement jsonElement3 : jsonArray3) {
                            JsonObject jsonObject4 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
                            if (jsonObject4 != null && (str2 = ResponsesModelKt.str(jsonObject4, "text")) != null) {
                                sb.append(str2);
                            }
                        }
                    }
                    if (jsonObject2.get((Object) "encrypted_content") != null) {
                        arrayList3.add(new JsonObject(MapsKt.minus((Map<? extends String, ? extends V>) MapsKt.minus(jsonObject2, "id"), NotificationCompat.CATEGORY_STATUS)));
                    }
                }
            }
        }
        StringBuilder sb3 = sb2;
        if (sb3.length() == 0 && this.visible.length() > 0) {
            sb2.append((CharSequence) this.visible);
        }
        Object obj4 = jsonObject.get((Object) "incomplete_details");
        JsonObject jsonObject5 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
        String str10 = jsonObject5 != null ? ResponsesModelKt.str(jsonObject5, HelperHandoff.KEY_REASON) : null;
        if (z && sb3.length() == 0 && arrayList4.isEmpty()) {
            throw new ModelError.ContentRefused();
        }
        if (this.incomplete && Intrinsics.areEqual(str10, "content_filter") && sb3.length() == 0 && arrayList4.isEmpty()) {
            throw new ModelError.ContentRefused();
        }
        List listPlus = (arrayList3.isEmpty() || arrayList4.isEmpty()) ? arrayList4 : CollectionsKt.plus((Collection) CollectionsKt.listOf(Part.ToolCall.copy$default((Part.ToolCall) CollectionsKt.first((List) arrayList4), null, null, null, new JsonArray(arrayList3).toString(), 7, null)), (Iterable) CollectionsKt.drop(arrayList4, 1));
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (sb.length() > 0) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            listCreateListBuilder.add(new Part.Thinking(string, (String) null, 2, (DefaultConstructorMarker) null));
        }
        if (sb3.length() > 0) {
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            listCreateListBuilder.add(new Part.Text(string2));
        }
        listCreateListBuilder.addAll(listPlus);
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        if (!arrayList4.isEmpty()) {
            stopReason = StopReason.ToolUse;
        } else if (this.incomplete && Intrinsics.areEqual(str10, "max_output_tokens")) {
            stopReason = StopReason.MaxTokens;
        } else {
            stopReason = this.incomplete ? StopReason.Other : StopReason.EndTurn;
        }
        return new ModelReply(listBuild, stopReason, usageOf((JsonElement) jsonObject.get((Object) "usage")));
    }

    private final Usage usageOf(JsonElement el) {
        Integer numUsageOf$int;
        JsonObject jsonObject = el instanceof JsonObject ? (JsonObject) el : null;
        if (jsonObject == null || (numUsageOf$int = usageOf$int(jsonObject, "input_tokens")) == null) {
            return null;
        }
        int iIntValue = numUsageOf$int.intValue();
        Object obj = jsonObject.get((Object) "input_tokens_details");
        Integer numUsageOf$int2 = usageOf$int(obj instanceof JsonObject ? (JsonObject) obj : null, "cached_tokens");
        Integer numUsageOf$int3 = usageOf$int(jsonObject, "output_tokens");
        int iIntValue2 = numUsageOf$int3 != null ? numUsageOf$int3.intValue() : 0;
        Object obj2 = jsonObject.get((Object) "output_tokens_details");
        Integer numUsageOf$int4 = usageOf$int(obj2 instanceof JsonObject ? (JsonObject) obj2 : null, "reasoning_tokens");
        return new Usage(iIntValue, iIntValue2, RangesKt.coerceAtMost(numUsageOf$int2 != null ? numUsageOf$int2.intValue() : 0, iIntValue), RangesKt.coerceIn(numUsageOf$int4 != null ? numUsageOf$int4.intValue() : 0, 0, iIntValue2), numUsageOf$int2 != null);
    }

    private static final Integer usageOf$int(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }
}
