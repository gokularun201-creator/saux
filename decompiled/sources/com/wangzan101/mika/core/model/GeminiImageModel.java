package com.wangzan101.mika.core.model;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.model.usage.ModelHttpAttempts;
import com.wangzan101.mika.core.run.trace.TraceCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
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
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: GeminiImageModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u0014\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/model/GeminiImageModel;", "Lcom/wangzan101/mika/core/model/ImageModel;", "baseUrl", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/ImageCapabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/ImageCapabilities;Lokhttp3/OkHttpClient;Ljava/util/Map;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/ImageCapabilities;", "name", "getName", "()Ljava/lang/String;", "endpoint", "json", "Lkotlinx/serialization/json/Json;", "generate", "Lcom/wangzan101/mika/core/model/ImageResponse;", "request", "Lcom/wangzan101/mika/core/model/ImageRequest;", "(Lcom/wangzan101/mika/core/model/ImageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkRequest", "", "parse", "body", "usageOf", "Lcom/wangzan101/mika/core/model/Usage;", "el", "Lkotlinx/serialization/json/JsonObject;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiImageModel implements ImageModel {
    private static final Companion Companion = new Companion(null);
    private static final Set<String> SAFETY_FINISHES = SetsKt.setOf((Object[]) new String[]{"SAFETY", "RECITATION", "PROHIBITED_CONTENT", "BLOCKLIST", "SPII"});
    private final String apiKey;
    private final ImageCapabilities capabilities;
    private final String endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final String model;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiImageModel$generate$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiImageModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.GeminiImageModel", f = "GeminiImageModel.kt", i = {}, l = {71}, m = "generate", n = {}, s = {})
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
            return GeminiImageModel.this.generate(null, this);
        }
    }

    public GeminiImageModel(String baseUrl, String apiKey, String model, ImageCapabilities capabilities, OkHttpClient http, Map<String, String> headers) {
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
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.GeminiImageModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiImageModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    public /* synthetic */ GeminiImageModel(String str, String str2, String str3, ImageCapabilities imageCapabilities, OkHttpClient okHttpClient, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "https://generativelanguage.googleapis.com" : str, str2, str3, imageCapabilities, okHttpClient, (i & 32) != 0 ? MapsKt.emptyMap() : map);
    }

    @Override // com.wangzan101.mika.core.model.ImageModel
    public ImageCapabilities getCapabilities() {
        return this.capabilities;
    }

    @Override // com.wangzan101.mika.core.model.ImageModel
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getModel() {
        return this.model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.model.ImageModel
    public Object generate(final ImageRequest imageRequest, Continuation<? super ImageResponse> continuation) throws ModelError, ImageError.Unsupported {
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
            checkRequest(imageRequest);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "contents", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiImageModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiImageModel.generate$lambda$11$lambda$7(imageRequest, (JsonArrayBuilder) obj);
                }
            });
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "generationConfig", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiImageModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiImageModel.generate$lambda$11$lambda$10(imageRequest, (JsonObjectBuilder) obj);
                }
            });
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            Request.Builder builderHeader = ClientHeadersKt.withHeaders(new Request.Builder().url(this.endpoint), this.headers).header("x-goog-api-key", this.apiKey);
            InferenceProtocol inferenceProtocol = InferenceProtocol.Gemini;
            CoroutineContext coroutineContext = anonymousClass1.get$context();
            if (coroutineContext.get(TraceCall.INSTANCE) != null || coroutineContext.get(ModelHttpAttempts.INSTANCE) != null) {
                builderHeader.tag(InferenceRequest.class, new InferenceRequest(inferenceProtocol, jsonObjectBuild, inferenceProtocol.getProvider()));
            }
            Request requestBuild = builderHeader.post(RequestBody.INSTANCE.create(jsonObjectBuild.toString(), MediaType.INSTANCE.get("application/json"))).build();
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
    public static final Unit generate$lambda$11$lambda$7$lambda$6$lambda$5(ImageRequest imageRequest, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (final ImageReference imageReference : imageRequest.getReferences()) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "inlineData", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiImageModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiImageModel.generate$lambda$11$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2$lambda$1(imageReference, (JsonObjectBuilder) obj);
                }
            });
            putJsonArray.add(jsonObjectBuilder.build());
        }
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "text", imageRequest.getPrompt());
        putJsonArray.add(jsonObjectBuilder2.build());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generate$lambda$11$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2$lambda$1(ImageReference imageReference, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "mimeType", imageReference.getMime());
        JsonElementBuildersKt.put(putJsonObject, McpCategory.DATA, Base64.getEncoder().encodeToString(imageReference.getBytes()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generate$lambda$11$lambda$10(final ImageRequest imageRequest, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonArray(putJsonObject, "responseModalities", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiImageModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiImageModel.generate$lambda$11$lambda$10$lambda$8((JsonArrayBuilder) obj);
            }
        });
        if (imageRequest.getCount() > 1) {
            JsonElementBuildersKt.put(putJsonObject, "candidateCount", Integer.valueOf(imageRequest.getCount()));
        }
        JsonElementBuildersKt.putJsonObject(putJsonObject, "imageConfig", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiImageModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiImageModel.generate$lambda$11$lambda$10$lambda$9(imageRequest, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generate$lambda$11$lambda$10$lambda$8(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.add(putJsonArray, "TEXT");
        JsonElementBuildersKt.add(putJsonArray, "IMAGE");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generate$lambda$11$lambda$10$lambda$9(ImageRequest imageRequest, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "aspectRatio", imageRequest.getAspect().getWire());
        return Unit.INSTANCE;
    }

    private final void checkRequest(ImageRequest request) throws ImageError.Unsupported {
        if (StringsKt.isBlank(request.getPrompt())) {
            throw new ImageError.Unsupported("prompt is empty");
        }
        int maxCount = getCapabilities().getMaxCount();
        int count = request.getCount();
        if (1 > count || count > maxCount) {
            throw new ImageError.Unsupported("count must be 1-" + getCapabilities().getMaxCount());
        }
        if (!getCapabilities().getAspects().contains(request.getAspect())) {
            throw new ImageError.Unsupported("aspect " + request.getAspect().getWire() + " is not supported by this model");
        }
        if (request.getReferences().size() > getCapabilities().getMaxReferences()) {
            throw new ImageError.Unsupported("at most " + getCapabilities().getMaxReferences() + " reference image(s)");
        }
        if (!request.getReferences().isEmpty() && !getCapabilities().getSupportsEdit()) {
            throw new ImageError.Unsupported("this model cannot edit from reference images");
        }
    }

    private final ImageResponse parse(String body) throws ModelError.ContentRefused, ModelError.BadResponse {
        String contentOrNull;
        String contentOrNull2;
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
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (JsonElement jsonElement2 : jsonArray) {
                JsonObject jsonObject3 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (jsonObject3 != null) {
                    Object obj3 = jsonObject3.get((Object) "finishReason");
                    JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    String contentOrNull3 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                    Object obj4 = jsonObject3.get((Object) "content");
                    JsonObject jsonObject4 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                    JsonElement jsonElement3 = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "parts") : null;
                    JsonArray jsonArray2 = jsonElement3 instanceof JsonArray ? (JsonArray) jsonElement3 : null;
                    if (jsonArray2 != null) {
                        for (JsonElement jsonElement4 : jsonArray2) {
                            JsonObject jsonObject5 = jsonElement4 instanceof JsonObject ? (JsonObject) jsonElement4 : null;
                            if (jsonObject5 != null) {
                                if (jsonObject5.get((Object) "inlineData") instanceof JsonObject) {
                                    Object obj5 = jsonObject5.get((Object) "inlineData");
                                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                                    Object obj6 = ((JsonObject) obj5).get((Object) McpCategory.DATA);
                                    JsonPrimitive jsonPrimitive3 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                                    if (jsonPrimitive3 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null) {
                                        ArrayList arrayList3 = arrayList;
                                        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, StringUtils.LF, null, null, 0, null, null, 62, null);
                                        if (!Boolean.valueOf(true ^ StringsKt.isBlank(strJoinToString$default)).booleanValue()) {
                                            strJoinToString$default = null;
                                        }
                                        arrayList3.add(ImageModelKt.decodeBase64Image(contentOrNull, strJoinToString$default));
                                    }
                                } else {
                                    Object obj7 = jsonObject5.get((Object) "text");
                                    JsonPrimitive jsonPrimitive4 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                                    if (jsonPrimitive4 != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive4)) != null && (!StringsKt.isBlank(contentOrNull2))) {
                                        Object obj8 = jsonObject5.get((Object) "text");
                                        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
                                        arrayList2.add(((JsonPrimitive) obj8).getContent());
                                    }
                                }
                            }
                        }
                    }
                    if (jsonArray2 == null && CollectionsKt.contains(SAFETY_FINISHES, contentOrNull3)) {
                        throw new ModelError.ContentRefused();
                    }
                }
            }
            if (arrayList.isEmpty()) {
                JsonArray jsonArray3 = jsonArray;
                if (!(jsonArray3 instanceof Collection) || !jsonArray3.isEmpty()) {
                    for (JsonElement jsonElement5 : jsonArray3) {
                        Set<String> set = SAFETY_FINISHES;
                        JsonObject jsonObject6 = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
                        JsonElement jsonElement6 = jsonObject6 != null ? (JsonElement) jsonObject6.get((Object) "finishReason") : null;
                        JsonPrimitive jsonPrimitive5 = jsonElement6 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement6 : null;
                        if (CollectionsKt.contains(set, jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null)) {
                            throw new ModelError.ContentRefused();
                        }
                    }
                }
                throw new ModelError.BadResponse("no image in response", null, 2, null);
            }
            Object obj9 = jsonObject.get((Object) "usageMetadata");
            return new ImageResponse(arrayList, usageOf(obj9 instanceof JsonObject ? (JsonObject) obj9 : null));
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            throw new ModelError.BadResponse(StringsKt.take(message, 200), e);
        }
    }

    private static final Integer usageOf$n(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    private final Usage usageOf(JsonObject el) {
        Usage usage = null;
        if (el == null) {
            return null;
        }
        Integer numUsageOf$n = usageOf$n(el, "promptTokenCount");
        if (numUsageOf$n != null) {
            int iIntValue = numUsageOf$n.intValue();
            Integer numUsageOf$n2 = usageOf$n(el, "candidatesTokenCount");
            int iIntValue2 = numUsageOf$n2 != null ? numUsageOf$n2.intValue() : 0;
            Integer numUsageOf$n3 = usageOf$n(el, "thoughtsTokenCount");
            int iIntValue3 = (numUsageOf$n3 != null ? numUsageOf$n3.intValue() : 0) + iIntValue2;
            Integer numUsageOf$n4 = usageOf$n(el, "cachedContentTokenCount");
            int iIntValue4 = numUsageOf$n4 != null ? numUsageOf$n4.intValue() : 0;
            Integer numUsageOf$n5 = usageOf$n(el, "thoughtsTokenCount");
            usage = new Usage(iIntValue, iIntValue3, iIntValue4, numUsageOf$n5 != null ? numUsageOf$n5.intValue() : 0, false, 16, null);
        }
        return usage;
    }

    /* JADX INFO: compiled from: GeminiImageModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/model/GeminiImageModel$Companion;", "", "<init>", "()V", "SAFETY_FINISHES", "", "", "getSAFETY_FINISHES", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getSAFETY_FINISHES() {
            return GeminiImageModel.SAFETY_FINISHES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generate$lambda$11$lambda$7(final ImageRequest imageRequest, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, "user");
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "parts", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiImageModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiImageModel.generate$lambda$11$lambda$7$lambda$6$lambda$5(imageRequest, (JsonArrayBuilder) obj);
            }
        });
        putJsonArray.add(jsonObjectBuilder.build());
        return Unit.INSTANCE;
    }
}
