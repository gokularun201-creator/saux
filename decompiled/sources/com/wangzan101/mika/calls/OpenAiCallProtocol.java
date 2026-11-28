package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.calls.PhoneCallPortKt;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: OpenAiCallProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u0006\u0010\u0017\u001a\u00020\u0005J\u0016\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/calls/OpenAiCallProtocol;", "", "<init>", "()V", "ENDPOINT", "", "MODEL", "VOICE", "configure", "config", "Lcom/wangzan101/mika/calls/VolcRealtimeConfig;", "errorKind", "Lcom/wangzan101/mika/calls/VolcRealtimeException$Kind;", "error", "Lkotlinx/serialization/json/JsonObject;", "truncate", "itemId", "index", "", "playedMs", "greeting", "text", "systemNote", "respond", "toolResult", "id", "result", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenAiCallProtocol {
    public static final int $stable = 0;
    public static final String ENDPOINT = "wss://api.openai.com/v1/realtime";
    public static final OpenAiCallProtocol INSTANCE = new OpenAiCallProtocol();
    public static final String MODEL = "gpt-realtime";
    public static final String VOICE = "marin";

    private OpenAiCallProtocol() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$7$lambda$6(final VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "realtime");
        JsonElementBuildersKt.put(putJsonObject, "instructions", volcRealtimeConfig.getSystemPrompt());
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "audio/pcm");
        JsonElementBuildersKt.put(jsonObjectBuilder, "rate", (Number) 24000);
        final JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        JsonElementBuildersKt.putJsonObject(putJsonObject, AudioCapabilityKt.AUDIO, new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.configure$lambda$7$lambda$6$lambda$5(jsonObjectBuild, volcRealtimeConfig, (JsonObjectBuilder) obj);
            }
        });
        if (volcRealtimeConfig.getEnablePhoneDtmf()) {
            putJsonObject.put("tools", VolcRealtimeProtocol.INSTANCE.phoneCallTools());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$7$lambda$6$lambda$5(final JsonObject jsonObject, final VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "input", new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.configure$lambda$7$lambda$6$lambda$5$lambda$3(jsonObject, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(putJsonObject, "output", new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.configure$lambda$7$lambda$6$lambda$5$lambda$4(jsonObject, volcRealtimeConfig, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$7$lambda$6$lambda$5$lambda$3(JsonObject jsonObject, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        putJsonObject.put("format", jsonObject);
        JsonElementBuildersKt.putJsonObject(putJsonObject, "transcription", new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.configure$lambda$7$lambda$6$lambda$5$lambda$3$lambda$1((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(putJsonObject, "turn_detection", new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.configure$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$7$lambda$6$lambda$5$lambda$3$lambda$1(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ProviderStore.USE_MODEL, "gpt-4o-mini-transcribe");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "server_vad");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$7$lambda$6$lambda$5$lambda$4(JsonObject jsonObject, VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        putJsonObject.put("format", jsonObject);
        JsonElementBuildersKt.put(putJsonObject, "voice", volcRealtimeConfig.getSpeaker());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r1.equals("insufficient_quota") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r1.equals("invalid_api_key") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r1.equals("insufficient_permissions") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r1.equals("rate_limit_exceeded") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return com.wangzan101.mika.calls.VolcRealtimeException.Kind.AUTH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return com.wangzan101.mika.calls.VolcRealtimeException.Kind.RATE_LIMITED;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.wangzan101.mika.calls.VolcRealtimeException.Kind errorKind(kotlinx.serialization.json.JsonObject r2) {
        /*
            r1 = this;
            if (r2 == 0) goto Lb
            com.wangzan101.mika.calls.VolcRealtimeProtocol r1 = com.wangzan101.mika.calls.VolcRealtimeProtocol.INSTANCE
            java.lang.String r0 = "code"
            java.lang.String r1 = r1.string(r2, r0)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L40
            int r2 = r1.hashCode()
            switch(r2) {
                case -1745575786: goto L34;
                case -1285339576: goto L28;
                case 221600882: goto L1f;
                case 1715548988: goto L16;
                default: goto L15;
            }
        L15:
            goto L40
        L16:
            java.lang.String r2 = "insufficient_quota"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3d
            goto L40
        L1f:
            java.lang.String r2 = "invalid_api_key"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L31
            goto L40
        L28:
            java.lang.String r2 = "insufficient_permissions"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L31
            goto L40
        L31:
            com.wangzan101.mika.calls.VolcRealtimeException$Kind r1 = com.wangzan101.mika.calls.VolcRealtimeException.Kind.AUTH
            goto L42
        L34:
            java.lang.String r2 = "rate_limit_exceeded"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3d
            goto L40
        L3d:
            com.wangzan101.mika.calls.VolcRealtimeException$Kind r1 = com.wangzan101.mika.calls.VolcRealtimeException.Kind.RATE_LIMITED
            goto L42
        L40:
            com.wangzan101.mika.calls.VolcRealtimeException$Kind r1 = com.wangzan101.mika.calls.VolcRealtimeException.Kind.PROVIDER
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.OpenAiCallProtocol.errorKind(kotlinx.serialization.json.JsonObject):com.wangzan101.mika.calls.VolcRealtimeException$Kind");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit greeting$lambda$10$lambda$9(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "instructions", "Speak this greeting verbatim: " + str);
        JsonElementBuildersKt.put(putJsonObject, "tool_choice", ProviderStore.USE_NONE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit systemNote$lambda$13$lambda$12(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "message");
        JsonElementBuildersKt.put(putJsonObject, InterfacesKt.DESCRIBED_ROLE, "system");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "input_text");
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", str);
        Unit unit = Unit.INSTANCE;
        putJsonObject.put("content", new JsonArray(CollectionsKt.listOf(jsonObjectBuilder.build())));
        return Unit.INSTANCE;
    }

    public final String respond() {
        return "{\"type\":\"response.create\"}";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolResult$lambda$15$lambda$14(String str, JsonObject jsonObject, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "function_call_output");
        JsonElementBuildersKt.put(putJsonObject, PhoneCallPortKt.CALL_ID_FIELD, str);
        JsonElementBuildersKt.put(putJsonObject, "output", jsonObject.toString());
        return Unit.INSTANCE;
    }

    public final String configure(final VolcRealtimeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "session.update");
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "session", new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.configure$lambda$7$lambda$6(config, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }

    public final String truncate(String itemId, int index, int playedMs) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "conversation.item.truncate");
        JsonElementBuildersKt.put(jsonObjectBuilder, "item_id", itemId);
        JsonElementBuildersKt.put(jsonObjectBuilder, "content_index", Integer.valueOf(index));
        JsonElementBuildersKt.put(jsonObjectBuilder, "audio_end_ms", Integer.valueOf(playedMs));
        return jsonObjectBuilder.build().toString();
    }

    public final String greeting(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "response.create");
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "response", new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.greeting$lambda$10$lambda$9(text, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }

    public final String systemNote(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "conversation.item.create");
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "item", new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.systemNote$lambda$13$lambda$12(text, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }

    public final String toolResult(final String id, final JsonObject result) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "conversation.item.create");
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "item", new Function1() { // from class: com.wangzan101.mika.calls.OpenAiCallProtocol$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCallProtocol.toolResult$lambda$15$lambda$14(id, result, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }
}
