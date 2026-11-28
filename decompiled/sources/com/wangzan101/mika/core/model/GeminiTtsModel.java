package com.wangzan101.mika.core.model;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.model.usage.ModelHttpAttempts;
import com.wangzan101.mika.core.run.trace.TraceCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: GeminiTtsModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/model/GeminiTtsModel;", "Lcom/wangzan101/mika/core/model/TtsModel;", "baseUrl", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/TtsCapabilities;Lokhttp3/OkHttpClient;Ljava/util/Map;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/TtsCapabilities;", "name", "getName", "()Ljava/lang/String;", "endpoint", "json", "Lkotlinx/serialization/json/Json;", "synthesize", "Lcom/wangzan101/mika/core/model/TtsResponse;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "(Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "body", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiTtsModel implements TtsModel {
    private final String apiKey;
    private final TtsCapabilities capabilities;
    private final String endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final String model;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiTtsModel$synthesize$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiTtsModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.GeminiTtsModel", f = "GeminiTtsModel.kt", i = {}, l = {60}, m = "synthesize", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiTtsModel.this.synthesize(null, this);
        }
    }

    public GeminiTtsModel(String baseUrl, String apiKey, String model, TtsCapabilities capabilities, OkHttpClient http, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.apiKey = apiKey;
        this.model = model;
        this.capabilities = capabilities;
        this.http = http;
        this.headers = headers;
        this.endpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/v1beta/models/" + model + ":generateContent";
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.GeminiTtsModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiTtsModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    public /* synthetic */ GeminiTtsModel(String str, String str2, String str3, TtsCapabilities ttsCapabilities, OkHttpClient okHttpClient, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "https://generativelanguage.googleapis.com" : str, str2, str3, ttsCapabilities, okHttpClient, (i & 32) != 0 ? MapsKt.emptyMap() : map);
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public TtsCapabilities getCapabilities() {
        return this.capabilities;
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public String getName() {
        return this.model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.model.TtsModel
    public Object synthesize(TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation) throws ModelError, TtsError.Unsupported {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExecute);
            final String string = StringsKt.trim((CharSequence) ttsRequest.getText()).toString();
            if (string.length() == 0) {
                throw new TtsError.Unsupported("text is empty");
            }
            if (string.length() > getCapabilities().getMaxChars()) {
                throw new TtsError.Unsupported("text is longer than " + getCapabilities().getMaxChars() + " characters");
            }
            final String voice = ttsRequest.getVoice();
            if (voice == null) {
                Set<String> voices = getCapabilities().getVoices();
                voice = voices != null ? (String) CollectionsKt.firstOrNull(voices) : null;
                if (voice == null) {
                    throw new TtsError.Unsupported("voice is required");
                }
            }
            Set<String> voices2 = getCapabilities().getVoices();
            if (voices2 != null && !voices2.contains(voice)) {
                throw new TtsError.Unsupported("voice " + voice + " is not supported");
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "contents", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiTtsModel$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiTtsModel.synthesize$lambda$11$lambda$5(string, (JsonArrayBuilder) obj);
                }
            });
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "generationConfig", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiTtsModel$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiTtsModel.synthesize$lambda$11$lambda$10(voice, (JsonObjectBuilder) obj);
                }
            });
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            Request.Builder builderHeaderOrReject = ApiKeyTextKt.headerOrReject(ClientHeadersKt.withHeaders(new Request.Builder().url(this.endpoint), this.headers), "x-goog-api-key", this.apiKey);
            InferenceProtocol inferenceProtocol = InferenceProtocol.Gemini;
            CoroutineContext coroutineContext = anonymousClass1.get$context();
            if (coroutineContext.get(TraceCall.INSTANCE) != null || coroutineContext.get(ModelHttpAttempts.INSTANCE) != null) {
                builderHeaderOrReject.tag(InferenceRequest.class, new InferenceRequest(inferenceProtocol, jsonObjectBuild, inferenceProtocol.getProvider()));
            }
            Request requestBuild = builderHeaderOrReject.post(RequestBody.INSTANCE.create(jsonObjectBuild.toString(), MediaType.INSTANCE.get("application/json"))).build();
            HttpSupport httpSupport = HttpSupport.INSTANCE;
            OkHttpClient okHttpClient = this.http;
            anonymousClass1.label = 1;
            objExecute = httpSupport.execute(okHttpClient, requestBuild, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objExecute);
        }
        RawResponse rawResponse = (RawResponse) objExecute;
        int status = rawResponse.getStatus();
        if (200 > status || status >= 300) {
            throw ModelHttp.INSTANCE.geminiError(rawResponse.getStatus(), rawResponse.getRetryAfter(), rawResponse.getBody(), this.model);
        }
        return parse(rawResponse.getBody());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$11$lambda$10(final String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonArray(putJsonObject, "responseModalities", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiTtsModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiTtsModel.synthesize$lambda$11$lambda$10$lambda$6((JsonArrayBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(putJsonObject, "speechConfig", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiTtsModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiTtsModel.synthesize$lambda$11$lambda$10$lambda$9(str, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$11$lambda$10$lambda$6(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.add(putJsonArray, "AUDIO");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$11$lambda$10$lambda$9(final String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "voiceConfig", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiTtsModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiTtsModel.synthesize$lambda$11$lambda$10$lambda$9$lambda$8(str, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$11$lambda$10$lambda$9$lambda$8(final String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "prebuiltVoiceConfig", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiTtsModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiTtsModel.synthesize$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(str, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "voiceName", str);
        return Unit.INSTANCE;
    }

    private final TtsResponse parse(String body) throws ModelError.ContentRefused, TtsError.TooLarge, TtsError.BadAudio, ModelError.BadResponse {
        String contentOrNull;
        try {
            JsonObject jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(body));
            Object obj = jsonObject.get((Object) "promptFeedback");
            JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
            JsonElement jsonElement = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "blockReason") : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null && JsonElementKt.getContentOrNull(jsonPrimitive) != null) {
                throw new ModelError.ContentRefused();
            }
            Object obj2 = jsonObject.get((Object) "candidates");
            JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArray == null) {
                throw new ModelError.BadResponse("missing candidates", null, 2, null);
            }
            for (JsonElement jsonElement2 : jsonArray) {
                JsonObject jsonObject3 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (jsonObject3 != null) {
                    Object obj3 = jsonObject3.get((Object) "content");
                    JsonObject jsonObject4 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                    JsonElement jsonElement3 = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "parts") : null;
                    JsonArray jsonArray2 = jsonElement3 instanceof JsonArray ? (JsonArray) jsonElement3 : null;
                    if (jsonArray2 != null) {
                        for (JsonElement jsonElement4 : jsonArray2) {
                            JsonObject jsonObject5 = jsonElement4 instanceof JsonObject ? (JsonObject) jsonElement4 : null;
                            JsonElement jsonElement5 = jsonObject5 != null ? (JsonElement) jsonObject5.get((Object) "inlineData") : null;
                            JsonObject jsonObject6 = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
                            if (jsonObject6 != null) {
                                Object obj4 = jsonObject6.get((Object) McpCategory.DATA);
                                JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                if (jsonPrimitive2 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                                    Object obj5 = jsonObject6.get((Object) "mimeType");
                                    JsonPrimitive jsonPrimitive3 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                                    String contentOrNull2 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                                    byte[] bArrDecodeBase64Audio = TtsModelKt.decodeBase64Audio(contentOrNull, contentOrNull2);
                                    TtsModelKt.checkTtsSize(bArrDecodeBase64Audio);
                                    if ((contentOrNull2 != null && StringsKt.contains((CharSequence) contentOrNull2, (CharSequence) "L16", true)) || (contentOrNull2 != null && StringsKt.contains((CharSequence) contentOrNull2, (CharSequence) "pcm", true))) {
                                        int iPcmRateOf = TtsModelKt.pcmRateOf(contentOrNull2);
                                        return new TtsResponse(TtsModelKt.wrapPcm16Wav$default(bArrDecodeBase64Audio, iPcmRateOf, 0, 4, null), "audio/wav", Integer.valueOf(iPcmRateOf), null, 8, null);
                                    }
                                    return new TtsResponse(bArrDecodeBase64Audio, TtsModelKt.audioMimeOrBad(bArrDecodeBase64Audio, contentOrNull2), null, null, 12, null);
                                }
                            }
                        }
                    }
                    Set of = SetsKt.setOf((Object[]) new String[]{"SAFETY", "PROHIBITED_CONTENT", "BLOCKLIST", "SPII"});
                    Object obj6 = jsonObject3.get((Object) "finishReason");
                    JsonPrimitive jsonPrimitive4 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                    if (CollectionsKt.contains(of, jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null)) {
                        throw new ModelError.ContentRefused();
                    }
                }
            }
            throw new ModelError.BadResponse("no audio in response", null, 2, null);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            throw new ModelError.BadResponse(StringsKt.take(message, 200), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$11$lambda$5$lambda$4$lambda$3(String str, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", str);
        putJsonArray.add(jsonObjectBuilder.build());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$11$lambda$5(final String str, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "parts", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiTtsModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiTtsModel.synthesize$lambda$11$lambda$5$lambda$4$lambda$3(str, (JsonArrayBuilder) obj);
            }
        });
        putJsonArray.add(jsonObjectBuilder.build());
        return Unit.INSTANCE;
    }
}
