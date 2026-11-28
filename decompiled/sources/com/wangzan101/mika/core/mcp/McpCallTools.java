package com.wangzan101.mika.core.mcp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.calls.PhoneCallPort;
import com.wangzan101.mika.core.calls.PhoneCallPortKt;
import com.wangzan101.mika.core.calls.PhoneCallTaskKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpCallTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpCallTools;", "", "calls", "Lcom/wangzan101/mika/core/calls/PhoneCallPort;", "<init>", "(Lcom/wangzan101/mika/core/calls/PhoneCallPort;)V", "schema", "Lkotlinx/serialization/json/JsonObject;", "name", "", "tools", "", "Lcom/wangzan101/mika/core/mcp/McpTaskTools$Tool;", "getTools", "()Ljava/util/List;", NotificationCompat.CATEGORY_CALL, "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callId", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpCallTools {
    public static final String ANSWER = "mika_call_answer";
    public static final String DIAL = "mika_call_dial";
    public static final String HANGUP = "mika_call_hangup";
    public static final String STATE = "mika_call_state";
    public static final String TAKEOVER = "mika_call_takeover";
    private final PhoneCallPort calls;
    private final List<McpTaskTools.Tool> tools;

    public McpCallTools(PhoneCallPort calls) {
        Intrinsics.checkNotNullParameter(calls, "calls");
        this.calls = calls;
        this.tools = CollectionsKt.listOf((Object[]) new McpTaskTools.Tool[]{new McpTaskTools.Tool(STATE, "Read native cellular call status, the current call_id when available, available SIMs, and AI call readiness. Never returns API keys.", schema(STATE), true), new McpTaskTools.Tool(DIAL, "Place one cellular call to a number explicitly requested by the user, using the phone's locally enabled AI calling feature. If the user gave an objective, include it as task, with their questions, background and limits when supplied. Carrier and Volcengine charges may apply. Never dial emergency, USSD or MMI codes. A submitted dial request is not proof of connection; follow mika_call_state. Never retry a dial after an uncertain response without checking state.", schema(DIAL), false), new McpTaskTools.Tool(ANSWER, "Answer the ringing cellular call identified by call_id from mika_call_state with the phone's locally configured Volcengine AI assistant. Requires local opt-in and ready credentials. If the call changed, do not answer the replacement automatically.", schema(ANSWER), false), new McpTaskTools.Tool(HANGUP, "Hang up the cellular call identified by call_id from mika_call_state. Use only at the user's request or under their agreed call policy. If the call changed, do not hang up the replacement automatically.", schema(HANGUP), false), new McpTaskTools.Tool(TAKEOVER, "Stop AI audio and give the active call back to the handset without hanging up.", schema(TAKEOVER), false)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit schema$lambda$5$lambda$3(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        if (Intrinsics.areEqual(str, DIAL)) {
            JsonElementBuildersKt.putJsonObject(putJsonObject, "number", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpCallTools$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpCallTools.schema$lambda$5$lambda$3$lambda$0((JsonObjectBuilder) obj);
                }
            });
            JsonElementBuildersKt.putJsonObject(putJsonObject, "sim_id", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpCallTools$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpCallTools.schema$lambda$5$lambda$3$lambda$1((JsonObjectBuilder) obj);
                }
            });
            putJsonObject.put("task", PhoneCallTaskKt.getPhoneCallTaskSchema());
        }
        if (Intrinsics.areEqual(str, ANSWER) || Intrinsics.areEqual(str, HANGUP)) {
            JsonElementBuildersKt.putJsonObject(putJsonObject, PhoneCallPortKt.CALL_ID_FIELD, new Function1() { // from class: com.wangzan101.mika.core.mcp.McpCallTools$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpCallTools.schema$lambda$5$lambda$3$lambda$2((JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit schema$lambda$5$lambda$3$lambda$0(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "minLength", (Number) 3);
        JsonElementBuildersKt.put(putJsonObject, "maxLength", (Number) 32);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit schema$lambda$5$lambda$3$lambda$1(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "description", "SIM id returned by mika_call_state; required when no unambiguous default exists.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit schema$lambda$5$lambda$3$lambda$2(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "minLength", (Number) 1);
        JsonElementBuildersKt.put(putJsonObject, "maxLength", (Number) 64);
        JsonElementBuildersKt.put(putJsonObject, "description", "Exact call_id returned by mika_call_state for this call.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit schema$lambda$5$lambda$4(String str, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        int iHashCode = str.hashCode();
        if (iHashCode != 167013540) {
            if (iHashCode != 1505502194) {
                JsonElementBuildersKt.add(putJsonArray, PhoneCallPortKt.CALL_ID_FIELD);
            } else {
                JsonElementBuildersKt.add(putJsonArray, PhoneCallPortKt.CALL_ID_FIELD);
            }
        } else if (str.equals(DIAL)) {
            JsonElementBuildersKt.add(putJsonArray, "number");
        }
        return Unit.INSTANCE;
    }

    public final List<McpTaskTools.Tool> getTools() {
        return this.tools;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x012f, code lost:
    
        if (r1 != null) goto L81;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call(java.lang.String r11, kotlinx.serialization.json.JsonObject r12, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonObject> r13) throws com.wangzan101.mika.core.mcp.McpTaskTools.ToolError {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.mcp.McpCallTools.call(java.lang.String, kotlinx.serialization.json.JsonObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String callId(JsonObject args) throws McpTaskTools.ToolError {
        String content;
        Object obj = args.get(PhoneCallPortKt.CALL_ID_FIELD);
        JsonPrimitive jsonPrimitive = null;
        JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive2 != null) {
            if (jsonPrimitive2.getIsString() && !StringsKt.isBlank(jsonPrimitive2.getContent()) && jsonPrimitive2.getContent().length() <= 64) {
                jsonPrimitive = jsonPrimitive2;
            }
            if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null) {
                return content;
            }
        }
        throw new McpTaskTools.ToolError("call_id must be the ID returned by mika_call_state");
    }

    private final JsonObject schema(final String name) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "object");
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "properties", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpCallTools$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpCallTools.schema$lambda$5$lambda$3(name, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "required", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpCallTools$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpCallTools.schema$lambda$5$lambda$4(name, (JsonArrayBuilder) obj);
            }
        });
        JsonElementBuildersKt.put(jsonObjectBuilder, "additionalProperties", (Boolean) false);
        return jsonObjectBuilder.build();
    }
}
