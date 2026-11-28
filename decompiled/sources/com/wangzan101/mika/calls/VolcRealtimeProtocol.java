package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.calls.PhoneCallPortKt;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.frontdesk.DeskPrompt;
import com.wangzan101.mika.core.frontdesk.DeskToolSet;
import com.wangzan101.mika.core.frontdesk.DeskTools;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: VolcRealtimeProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)J\u001e\u0010*\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\tJ\u0016\u0010.\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)J\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u000200J(\u00102\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002060504J\u000e\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0005J\u000e\u0010:\u001a\u0002082\u0006\u0010;\u001a\u000206J\u0016\u0010B\u001a\u0002082\u0006\u0010C\u001a\u00020\u00052\u0006\u0010;\u001a\u000206J\u0010\u0010D\u001a\u00020\t2\b\u0010C\u001a\u0004\u0018\u00010\u0005J\u0016\u0010F\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005J\u0016\u0010H\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010I\u001a\u000208J\u000e\u0010J\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J3\u0010K\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0019\b\u0002\u0010M\u001a\u0013\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P0N¢\u0006\u0002\bQH\u0002J\u0010\u0010R\u001a\u0004\u0018\u0001062\u0006\u0010G\u001a\u00020\u0005J\u0010\u0010S\u001a\u0004\u0018\u00010,2\u0006\u0010T\u001a\u000206J\u0014\u0010U\u001a\u0004\u0018\u00010\u0005*\u0002062\u0006\u0010V\u001a\u00020\u0005J\u0015\u0010W\u001a\u0004\u0018\u00010X2\u0006\u0010T\u001a\u000206¢\u0006\u0002\u0010YR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050=¢\u0006\b\n\u0000\u001a\u0004\bA\u0010?R\u000e\u0010E\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeProtocol;", "", "<init>", "()V", "ENDPOINT", "", "RESOURCE", "LEGACY_APP_KEY", "INPUT_RATE", "", "OUTPUT_RATE", "CHUNK_BYTES", "MAX_INPUT_BYTES", "MAX_FRAME_CHARS", "MAX_OUTPUT_BYTES", "SESSION_CREATED", "SESSION_UPDATED", "FUNCTION_CALL", "DTMF_FUNCTION", "MAX_DTMF_DIGITS", "MAX_UTTERANCE_CHARS", "MAX_FUNCTION_CALLS", "MAX_FUNCTION_BATCH", "MAX_FUNCTION_ARGUMENT_CHARS", "MAX_TOOL_RESULT_CHARS", "SESSION_CLOSED", "INPUT_AUDIO_COMMITTED", "USER_STARTED", "USER_DELTA", "USER_COMPLETED", "USER_FAILED", "TEXT_DELTA", "TEXT_DONE", "AUDIO_STARTED", "AUDIO_DELTA", "AUDIO_DONE", "CANCELED", "ERROR", "create", "eventId", "config", "Lcom/wangzan101/mika/calls/VolcRealtimeConfig;", AudioCapabilityKt.AUDIO, "bytes", "", "count", "enableTools", "phoneTools", "Lkotlinx/serialization/json/JsonArray;", "phoneCallTools", "toolResults", "results", "", "Lkotlin/Pair;", "Lkotlinx/serialization/json/JsonObject;", "validCallId", "", "id", "validDtmfArguments", "arguments", "deskToolNames", "", "getDeskToolNames", "()Ljava/util/Set;", "phoneDeskToolNames", "getPhoneDeskToolNames", "validDeskArguments", "name", "maxArgumentCharsFor", "MAX_WORDS_ARGUMENT_CHARS", "greeting", "text", "mute", "muted", AppAfterTask.CLOSE, "message", "type", "payload", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "parse", "pcm", "frame", "string", "key", "errorCode", "", "(Lkotlinx/serialization/json/JsonObject;)Ljava/lang/Long;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VolcRealtimeProtocol {
    public static final int $stable;
    public static final String AUDIO_DELTA = "response.output_audio.delta";
    public static final String AUDIO_DONE = "response.output_audio.done";
    public static final String AUDIO_STARTED = "response.output_audio.started";
    public static final String CANCELED = "response.canceled";
    public static final int CHUNK_BYTES = 640;
    public static final String DTMF_FUNCTION = "send_dtmf";
    public static final String ENDPOINT = "wss://openspeech.bytedance.com/api/v3/duplex/realtime/dialogue";
    public static final String ERROR = "error";
    public static final String FUNCTION_CALL = "response.function_call_arguments.done";
    public static final String INPUT_AUDIO_COMMITTED = "input_audio_buffer.committed";
    public static final int INPUT_RATE = 16000;
    public static final VolcRealtimeProtocol INSTANCE = new VolcRealtimeProtocol();
    public static final String LEGACY_APP_KEY = "PlgvMymc7f3tQnJ6";
    public static final int MAX_DTMF_DIGITS = 32;
    public static final int MAX_FRAME_CHARS = 73728;
    public static final int MAX_FUNCTION_ARGUMENT_CHARS = 256;
    public static final int MAX_FUNCTION_BATCH = 8;
    public static final int MAX_FUNCTION_CALLS = 128;
    public static final int MAX_INPUT_BYTES = 3200;
    private static final int MAX_OUTPUT_BYTES = 48000;
    public static final int MAX_TOOL_RESULT_CHARS = 2048;
    public static final int MAX_UTTERANCE_CHARS = 4096;
    private static final int MAX_WORDS_ARGUMENT_CHARS = 27904;
    public static final int OUTPUT_RATE = 24000;
    public static final String RESOURCE = "volc.speech.dialog";
    public static final String SESSION_CLOSED = "session.closed";
    public static final String SESSION_CREATED = "session.created";
    public static final String SESSION_UPDATED = "session.updated";
    public static final String TEXT_DELTA = "response.output_text.delta";
    public static final String TEXT_DONE = "response.output_text.done";
    public static final String USER_COMPLETED = "conversation.item.input_audio_transcription.completed";
    public static final String USER_DELTA = "conversation.item.input_audio_transcription.delta";
    public static final String USER_FAILED = "conversation.item.input_audio_transcription.failed";
    public static final String USER_STARTED = "conversation.item.input_audio_transcription.started";
    private static final Set<String> deskToolNames;
    private static final Set<String> phoneDeskToolNames;

    private VolcRealtimeProtocol() {
    }

    public final String create(String eventId, final VolcRealtimeConfig config) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(config, "config");
        return message("session.create", eventId, new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.create$lambda$7(config, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$7(final VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder message) {
        Intrinsics.checkNotNullParameter(message, "$this$message");
        JsonElementBuildersKt.putJsonObject(message, "session", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.create$lambda$7$lambda$6(volcRealtimeConfig, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$7$lambda$6(final VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder putJsonObject) {
        String systemPrompt;
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ProviderStore.USE_MODEL, volcRealtimeConfig.getModel());
        if (volcRealtimeConfig.getAgentTools()) {
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{DeskPrompt.INSTANCE.user(true, volcRealtimeConfig.getDeskPersona()), volcRealtimeConfig.getSystemPrompt()});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            systemPrompt = CollectionsKt.joinToString$default(arrayList, "\n\n", null, null, 0, null, null, 62, null);
        } else {
            systemPrompt = volcRealtimeConfig.getSystemPrompt();
        }
        if (!StringsKt.isBlank(systemPrompt)) {
            JsonElementBuildersKt.put(putJsonObject, "instructions", systemPrompt);
        }
        JsonElementBuildersKt.putJsonObject(putJsonObject, AudioCapabilityKt.AUDIO, new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return VolcRealtimeProtocol.create$lambda$7$lambda$6$lambda$5(volcRealtimeConfig, (JsonObjectBuilder) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$7$lambda$6$lambda$5(final VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "input", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.create$lambda$7$lambda$6$lambda$5$lambda$2((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(putJsonObject, "output", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.create$lambda$7$lambda$6$lambda$5$lambda$4(volcRealtimeConfig, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$7$lambda$6$lambda$5$lambda$2(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "format", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.create$lambda$7$lambda$6$lambda$5$lambda$2$lambda$1((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$7$lambda$6$lambda$5$lambda$2$lambda$1(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "pcm");
        JsonElementBuildersKt.put(putJsonObject, "rate", (Number) 16000);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$7$lambda$6$lambda$5$lambda$4(VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "format", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.create$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.put(putJsonObject, "voice", volcRealtimeConfig.getSpeaker());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "pcm_s16le");
        JsonElementBuildersKt.put(putJsonObject, "rate", (Number) 24000);
        return Unit.INSTANCE;
    }

    public final String audio(String eventId, final byte[] bytes, final int count) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return message("input_audio_buffer.append", eventId, new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.audio$lambda$8(bytes, count, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit audio$lambda$8(byte[] bArr, int i, JsonObjectBuilder message) {
        Intrinsics.checkNotNullParameter(message, "$this$message");
        Base64.Encoder encoder = Base64.getEncoder();
        if (bArr.length != i) {
            bArr = Arrays.copyOf(bArr, i);
            Intrinsics.checkNotNullExpressionValue(bArr, "copyOf(...)");
        }
        JsonElementBuildersKt.put(message, AudioCapabilityKt.AUDIO, encoder.encodeToString(bArr));
        return Unit.INSTANCE;
    }

    public final String enableTools(String eventId, final VolcRealtimeConfig config) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(config, "config");
        return message("session.update", eventId, new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.enableTools$lambda$11(config, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enableTools$lambda$11(final VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder message) {
        Intrinsics.checkNotNullParameter(message, "$this$message");
        JsonElementBuildersKt.putJsonObject(message, "session", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.enableTools$lambda$11$lambda$10(volcRealtimeConfig, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enableTools$lambda$11$lambda$10(VolcRealtimeConfig volcRealtimeConfig, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        ArrayList arrayList = new ArrayList();
        if (volcRealtimeConfig.getEnablePhoneDtmf()) {
            arrayList.addAll(INSTANCE.phoneCallTools());
        }
        if (volcRealtimeConfig.getAgentTools()) {
            arrayList.addAll(DeskTools.INSTANCE.specs(DeskToolSet.User));
        }
        Unit unit = Unit.INSTANCE;
        putJsonObject.put("tools", new JsonArray(arrayList));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit phoneTools$lambda$15$lambda$14(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "object");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "properties", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.phoneTools$lambda$15$lambda$14$lambda$13((JsonObjectBuilder) obj);
            }
        });
        putJsonObject.put("required", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive("digits"))));
        JsonElementBuildersKt.put(putJsonObject, "additionalProperties", (Boolean) false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit phoneTools$lambda$15$lambda$14$lambda$13(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "digits", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.phoneTools$lambda$15$lambda$14$lambda$13$lambda$12((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit phoneTools$lambda$15$lambda$14$lambda$13$lambda$12(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "pattern", "^[0-9*#]{1,32}$");
        JsonElementBuildersKt.put(putJsonObject, "minLength", (Number) 1);
        JsonElementBuildersKt.put(putJsonObject, "maxLength", (Number) 32);
        JsonElementBuildersKt.put(putJsonObject, "description", "按顺序发送的电话按键，只能含0-9、*、#，最多32个。");
        return Unit.INSTANCE;
    }

    public final JsonArray phoneCallTools() {
        return new JsonArray(CollectionsKt.plus((Collection) phoneTools(), (Iterable) DeskTools.INSTANCE.specs(DeskToolSet.Phone)));
    }

    public final String toolResults(String eventId, final List<Pair<String, JsonObject>> results) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(results, "results");
        return message("conversation.item.create", eventId, new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.toolResults$lambda$19(results, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolResults$lambda$19(List list, JsonObjectBuilder message) {
        Intrinsics.checkNotNullParameter(message, "$this$message");
        List<Pair> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Pair pair : list2) {
            String str = (String) pair.component1();
            JsonObject jsonObject = (JsonObject) pair.component2();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, PhoneCallPortKt.CALL_ID_FIELD, str);
            JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, "tool");
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "input_text");
            JsonElementBuildersKt.put(jsonObjectBuilder2, "text", jsonObject.toString());
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder.put("content", new JsonArray(CollectionsKt.listOf(jsonObjectBuilder2.build())));
            arrayList.add(jsonObjectBuilder.build());
        }
        message.put("items", new JsonArray(arrayList));
        return Unit.INSTANCE;
    }

    public final boolean validCallId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int length = id.length();
        if (1 > length || length >= 129) {
            return false;
        }
        String str = id;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                return false;
            }
        }
        return true;
    }

    public final boolean validDtmfArguments(JsonObject arguments) {
        int length;
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        String strString = string(arguments, "digits");
        if (strString == null || !Intrinsics.areEqual(arguments.keySet(), SetsKt.setOf("digits")) || 1 > (length = strString.length()) || length >= 33) {
            return false;
        }
        String str = strString;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (('0' > cCharAt || cCharAt >= ':') && cCharAt != '*' && cCharAt != '#') {
                return false;
            }
        }
        return true;
    }

    static {
        List<JsonObject> listSpecs = DeskTools.INSTANCE.specs(DeskToolSet.User);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSpecs, 10));
        Iterator<T> it = listSpecs.iterator();
        while (it.hasNext()) {
            String strString = INSTANCE.string((JsonObject) it.next(), "name");
            Intrinsics.checkNotNull(strString);
            arrayList.add(strString);
        }
        deskToolNames = CollectionsKt.toSet(arrayList);
        List<JsonObject> listSpecs2 = DeskTools.INSTANCE.specs(DeskToolSet.Phone);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSpecs2, 10));
        Iterator<T> it2 = listSpecs2.iterator();
        while (it2.hasNext()) {
            String strString2 = INSTANCE.string((JsonObject) it2.next(), "name");
            Intrinsics.checkNotNull(strString2);
            arrayList2.add(strString2);
        }
        phoneDeskToolNames = CollectionsKt.toSet(arrayList2);
        $stable = 8;
    }

    public final Set<String> getDeskToolNames() {
        return deskToolNames;
    }

    public final Set<String> getPhoneDeskToolNames() {
        return phoneDeskToolNames;
    }

    public final boolean validDeskArguments(String name, JsonObject arguments) {
        ArrayList arrayListEmptyList;
        Object next;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Iterator it = CollectionsKt.plus((Collection) DeskTools.INSTANCE.specs(DeskToolSet.User), (Iterable) DeskTools.INSTANCE.specs(DeskToolSet.Phone)).iterator();
        do {
            arrayListEmptyList = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(INSTANCE.string((JsonObject) next, "name"), name));
        JsonObject jsonObject = (JsonObject) next;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "parameters") : null;
        JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject2 == null) {
            return false;
        }
        Object obj = jsonObject2.get((Object) "properties");
        JsonObject jsonObject3 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject3 == null || (setKeySet = jsonObject3.keySet()) == null) {
            return false;
        }
        Object obj2 = jsonObject2.get((Object) "required");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray != null) {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement2 : jsonArray) {
                JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                if (content != null) {
                    arrayList.add(content);
                }
            }
            arrayListEmptyList = arrayList;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        if (!setKeySet.containsAll(arguments.keySet())) {
            return false;
        }
        Collection<JsonElement> collectionValues = arguments.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            for (JsonElement jsonElement3 : collectionValues) {
                if (!(jsonElement3 instanceof JsonPrimitive) || !((JsonPrimitive) jsonElement3).getIsString()) {
                    return false;
                }
            }
        }
        List list = arrayListEmptyList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String strString = INSTANCE.string(arguments, (String) it2.next());
                if (strString == null || StringsKt.isBlank(strString)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0037 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int maxArgumentCharsFor(String name) {
        if (name != null) {
            switch (name.hashCode()) {
                case -2116983254:
                    if (name.equals(DeskTools.DISPATCH)) {
                        return MAX_WORDS_ARGUMENT_CHARS;
                    }
                    break;
                case -1665117843:
                    if (name.equals(DeskTools.ASK_OWNER)) {
                        return MAX_WORDS_ARGUMENT_CHARS;
                    }
                    break;
                case -1571636182:
                    if (name.equals(DeskTools.CANCEL)) {
                        return MAX_WORDS_ARGUMENT_CHARS;
                    }
                    break;
                case -311503514:
                    if (name.equals(DeskTools.ANSWER)) {
                        return MAX_WORDS_ARGUMENT_CHARS;
                    }
                    break;
                case 164668203:
                    if (name.equals(DeskTools.ADD)) {
                        return MAX_WORDS_ARGUMENT_CHARS;
                    }
                    break;
            }
        }
        return 256;
    }

    public final String greeting(String eventId, final String text) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(text, "text");
        return message("speech_text_buffer.commit", eventId, new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.greeting$lambda$28(text, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit greeting$lambda$28(String str, JsonObjectBuilder message) {
        Intrinsics.checkNotNullParameter(message, "$this$message");
        JsonElementBuildersKt.put(message, "text", str);
        return Unit.INSTANCE;
    }

    public final String mute(String eventId, boolean muted) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        return message$default(this, muted ? "input_audio_mute.commit" : "input_audio_unmute.commit", eventId, null, 4, null);
    }

    public final String close(String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        return message$default(this, "session.close", eventId, null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String message$default(VolcRealtimeProtocol volcRealtimeProtocol, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VolcRealtimeProtocol.message$lambda$29((JsonObjectBuilder) obj2);
                }
            };
        }
        return volcRealtimeProtocol.message(str, str2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit message$lambda$29(JsonObjectBuilder jsonObjectBuilder) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        return Unit.INSTANCE;
    }

    public final JsonObject parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() > 73728) {
            return null;
        }
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(text);
            JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            if (jsonObject == null) {
                return null;
            }
            String strString = INSTANCE.string(jsonObject, "type");
            if (strString == null || StringsKt.isBlank(strString)) {
                return null;
            }
            return jsonObject;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final byte[] pcm(JsonObject frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        String strString = string(frame, "delta");
        if (strString == null || strString.length() > 64000) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(strString);
            if (bArrDecode.length > MAX_OUTPUT_BYTES || bArrDecode.length % 2 != 0) {
                return null;
            }
            return bArrDecode;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String string(JsonObject jsonObject, String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = jsonObject.get((Object) key);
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

    public final Long errorCode(JsonObject frame) {
        String content;
        String content2;
        String content3;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Object obj = frame.get("error");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "code") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null && (content3 = jsonPrimitive.getContent()) != null && (longOrNull = StringsKt.toLongOrNull(content3)) != null) {
            return longOrNull;
        }
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "status_code") : null;
        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        Long longOrNull2 = (jsonPrimitive2 == null || (content2 = jsonPrimitive2.getContent()) == null) ? null : StringsKt.toLongOrNull(content2);
        if (longOrNull2 != null) {
            return longOrNull2;
        }
        Object obj2 = frame.get("code");
        JsonPrimitive jsonPrimitive3 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive3 == null || (content = jsonPrimitive3.getContent()) == null) {
            return null;
        }
        return StringsKt.toLongOrNull(content);
    }

    public final JsonArray phoneTools() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "function");
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", DTMF_FUNCTION);
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "在电话语音菜单明确要求按键时，发送真正的电话DTMF按键；说出数字不能代替按键。仅按本次任务和听到的菜单选择，不猜测密码或验证码。等待工具结果，失败时不得声称按键成功。");
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "parameters", new Function1() { // from class: com.wangzan101.mika.calls.VolcRealtimeProtocol$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VolcRealtimeProtocol.phoneTools$lambda$15$lambda$14((JsonObjectBuilder) obj);
            }
        });
        return new JsonArray(CollectionsKt.listOf(jsonObjectBuilder.build()));
    }

    private final String message(String type, String eventId, Function1<? super JsonObjectBuilder, Unit> payload) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", type);
        JsonElementBuildersKt.put(jsonObjectBuilder, "event_id", eventId);
        payload.invoke(jsonObjectBuilder);
        return jsonObjectBuilder.build().toString();
    }
}
