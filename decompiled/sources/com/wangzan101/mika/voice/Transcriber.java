package com.wangzan101.mika.voice;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.transcribe.TranscribeCapabilityKt;
import com.wangzan101.mika.core.model.ApiKeyTextKt;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelHttp;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: Transcriber.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJV\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u0006*\u00020 2\u0006\u0010!\u001a\u00020\u0006H\u0002J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0013H\u0002J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/voice/Transcriber;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "", "<init>", "(Lokhttp3/OkHttpClient;Ljava/util/Map;)V", "json", "Lkotlinx/serialization/json/Json;", TranscribeCapabilityKt.TRANSCRIBE, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "key", ProviderStore.USE_MODEL, "method", "Lcom/wangzan101/mika/voice/TranscribeMethod;", "wav", "", "language", "mime", "filename", "(Lcom/wangzan101/mika/settings/Provider;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/TranscribeMethod;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "builder", "Lokhttp3/Request$Builder;", ImagesContract.URL, "gemini", "", "parse", "body", "str", "Lkotlinx/serialization/json/JsonObject;", "k", "base64", "b", "formatOf", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Transcriber {
    private static final String INSTRUCTION = "Transcribe this recording word for word. Output only the transcript text.";
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final MediaType JSON = MediaType.INSTANCE.get("application/json");

    /* JADX INFO: compiled from: Transcriber.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TranscribeMethod.values().length];
            try {
                iArr[TranscribeMethod.AudioTranscriptions.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TranscribeMethod.ChatInputAudio.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TranscribeMethod.ChatInputAudioUri.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TranscribeMethod.ChatInputAudioOnly.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TranscribeMethod.GeminiInline.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.Transcriber$transcribe$1, reason: invalid class name */
    /* JADX INFO: compiled from: Transcriber.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.Transcriber", f = "Transcriber.kt", i = {0, 0, 0}, l = {95}, m = TranscribeCapabilityKt.TRANSCRIBE, n = {ProviderStore.USE_MODEL, "method", "gemini"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Transcriber.this.transcribe(null, null, null, null, null, null, null, null, this);
        }
    }

    public Transcriber(OkHttpClient http, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.http = http;
        this.headers = headers;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.voice.Transcriber$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Transcriber.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    public /* synthetic */ Transcriber(OkHttpClient okHttpClient, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? MapsKt.emptyMap() : map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final Object transcribe(Provider provider, String str, String str2, TranscribeMethod transcribeMethod, final byte[] bArr, String str3, final String str4, String str5, Continuation<? super String> continuation) throws ModelError {
        AnonymousClass1 anonymousClass1;
        String str6;
        Request requestBuild;
        ?? r14;
        Transcriber transcriber;
        TranscribeMethod transcribeMethod2;
        String str7;
        ?? r1;
        Transcriber transcriber2;
        Transcriber transcriber3;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objSend = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSend);
            String strTrimEnd = StringsKt.trimEnd(StringsKt.trim((CharSequence) provider.getBaseUrl()).toString(), IOUtils.DIR_SEPARATOR_UNIX);
            boolean z = provider.getKind() == ProviderConfig.Kind.Gemini;
            final String of = formatOf(str4);
            int i2 = WhenMappings.$EnumSwitchMapping$0[transcribeMethod.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3 || i2 == 4) {
                    final String strBase64 = transcribeMethod == TranscribeMethod.ChatInputAudio ? base64(bArr) : "data:" + str4 + ";base64," + base64(bArr);
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, str2);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "stream", Boxing.boxBoolean(false));
                    JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, InterfacesKt.DESCRIBED_ROLE, "user");
                    JsonArrayBuilder jsonArrayBuilder2 = new JsonArrayBuilder();
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "type", "input_audio");
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder3, "input_audio", new Function1() { // from class: com.wangzan101.mika.voice.Transcriber$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Transcriber.transcribe$lambda$8$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2(strBase64, of, (JsonObjectBuilder) obj);
                        }
                    });
                    jsonArrayBuilder2.add(jsonObjectBuilder3.build());
                    if (transcribeMethod != TranscribeMethod.ChatInputAudioOnly) {
                        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "type", "text");
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "text", INSTRUCTION);
                        jsonArrayBuilder2.add(jsonObjectBuilder4.build());
                    }
                    Unit unit = Unit.INSTANCE;
                    jsonObjectBuilder2.put("content", jsonArrayBuilder2.build());
                    jsonArrayBuilder.add(jsonObjectBuilder2.build());
                    Unit unit2 = Unit.INSTANCE;
                    jsonObjectBuilder.put("messages", jsonArrayBuilder.build());
                    Transcriber transcriber4 = this;
                    requestBuild = transcriber4.builder(strTrimEnd + "/chat/completions", str, z).post(RequestBody.INSTANCE.create(jsonObjectBuilder.build().toString(), JSON)).build();
                    str6 = str2;
                    transcriber2 = transcriber4;
                } else {
                    if (i2 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                    JsonArrayBuilder jsonArrayBuilder3 = new JsonArrayBuilder();
                    JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
                    JsonArrayBuilder jsonArrayBuilder4 = new JsonArrayBuilder();
                    JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder7, "inline_data", new Function1() { // from class: com.wangzan101.mika.voice.Transcriber$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Transcriber.transcribe$lambda$15$lambda$14$lambda$13$lambda$12$lambda$10$lambda$9(str4, this, bArr, (JsonObjectBuilder) obj);
                        }
                    });
                    jsonArrayBuilder4.add(jsonObjectBuilder7.build());
                    JsonObjectBuilder jsonObjectBuilder8 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder8, "text", INSTRUCTION);
                    jsonArrayBuilder4.add(jsonObjectBuilder8.build());
                    Unit unit3 = Unit.INSTANCE;
                    jsonObjectBuilder6.put("parts", jsonArrayBuilder4.build());
                    jsonArrayBuilder3.add(jsonObjectBuilder6.build());
                    Unit unit4 = Unit.INSTANCE;
                    jsonObjectBuilder5.put("contents", jsonArrayBuilder3.build());
                    requestBuild = builder(strTrimEnd + "/v1beta/models/" + str2 + ":generateContent", str, z).post(RequestBody.INSTANCE.create(jsonObjectBuilder5.build().toString(), JSON)).build();
                    transcriber2 = this;
                    str6 = str2;
                }
                r14 = z;
                transcriber = transcriber2;
            } else {
                anonymousClass2 = anonymousClass2;
                coroutine_suspended = coroutine_suspended;
                Transcriber transcriber5 = this;
                boolean z2 = z;
                str6 = str2;
                MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder(null, 1, false ? 1 : 0).setType(MultipartBody.FORM).addFormDataPart("file", str5, RequestBody.Companion.create$default(RequestBody.INSTANCE, bArr, MediaType.INSTANCE.get(str4), 0, 0, 6, (Object) null)).addFormDataPart(ProviderStore.USE_MODEL, str6);
                String str8 = str3;
                if (str8 != null && !StringsKt.isBlank(str8)) {
                    builderAddFormDataPart.addFormDataPart("language", str3);
                }
                requestBuild = transcriber5.builder(strTrimEnd + "/audio/transcriptions", str, z2).post(builderAddFormDataPart.build()).build();
                transcriber = transcriber5;
                r14 = z2;
            }
            ModelHttp modelHttp = ModelHttp.INSTANCE;
            OkHttpClient okHttpClient = transcriber.http;
            AnonymousClass1 anonymousClass3 = anonymousClass2;
            anonymousClass3.L$0 = str6;
            anonymousClass3.L$1 = transcribeMethod;
            anonymousClass3.I$0 = r14;
            anonymousClass3.label = 1;
            objSend = modelHttp.send(okHttpClient, requestBuild, anonymousClass3);
            Object obj = coroutine_suspended;
            if (objSend == obj) {
                return obj;
            }
            transcribeMethod2 = transcribeMethod;
            str7 = str6;
            r1 = r14;
            transcriber3 = transcriber;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = anonymousClass2.I$0;
            transcribeMethod2 = (TranscribeMethod) anonymousClass2.L$1;
            str7 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objSend);
            transcriber3 = this;
            r1 = i3;
        }
        ModelHttp.Reply reply = (ModelHttp.Reply) objSend;
        if (reply.getOk()) {
            return transcriber3.parse(transcribeMethod2, reply.getBody());
        }
        if (r1 != 0) {
            throw ModelHttp.INSTANCE.geminiError(reply.getStatus(), reply.getRetryAfter(), reply.getBody(), str7);
        }
        throw ModelHttp.INSTANCE.openAiError(reply.getStatus(), reply.getRetryAfter(), reply.getBody(), str7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit transcribe$lambda$8$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2(String str, String str2, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, McpCategory.DATA, str);
        JsonElementBuildersKt.put(putJsonObject, "format", str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit transcribe$lambda$15$lambda$14$lambda$13$lambda$12$lambda$10$lambda$9(String str, Transcriber transcriber, byte[] bArr, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "mime_type", str);
        JsonElementBuildersKt.put(putJsonObject, McpCategory.DATA, transcriber.base64(bArr));
        return Unit.INSTANCE;
    }

    private final Request.Builder builder(String url, String key, boolean gemini) throws ModelError.IllegalHeader {
        Request.Builder builderUrl = new Request.Builder().url(url);
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            ApiKeyTextKt.headerOrReject(builderUrl, entry.getKey(), entry.getValue());
        }
        String str = key;
        if (str != null && str.length() != 0) {
            if (gemini) {
                ApiKeyTextKt.headerOrReject(builderUrl, "x-goog-api-key", key);
            } else {
                ApiKeyTextKt.headerOrReject(builderUrl, "Authorization", "Bearer " + key);
            }
        }
        return builderUrl;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0168  */
    private final String parse(TranscribeMethod method, String body) throws ModelError.BadResponse {
        JsonObject jsonObject;
        String str;
        try {
            JsonElement toJsonElement = this.json.parseToJsonElement(body);
            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (Exception unused) {
        }
        if (jsonObject == null) {
            throw new ModelError.BadResponse("not json: " + StringsKt.take(body, 120), null, 2, null);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[method.ordinal()];
        if (i == 1) {
            str = str(jsonObject, "text");
        } else if (i == 2 || i == 3 || i == 4) {
            Object obj = jsonObject.get("choices");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            JsonElement jsonElement = jsonArray != null ? (JsonElement) CollectionsKt.firstOrNull((List) jsonArray) : null;
            JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            JsonElement jsonElement2 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "message") : null;
            JsonObject jsonObject3 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            Object obj2 = jsonObject3 != null ? (JsonElement) jsonObject3.get((Object) "content") : null;
            if (obj2 instanceof JsonPrimitive) {
                str = JsonElementKt.getContentOrNull((JsonPrimitive) obj2);
            } else if (obj2 instanceof JsonArray) {
                ArrayList arrayList = new ArrayList();
                for (JsonElement jsonElement3 : (Iterable) obj2) {
                    JsonObject jsonObject4 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
                    String str2 = jsonObject4 != null ? str(jsonObject4, "text") : null;
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                str = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
            } else {
                str = null;
            }
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            Object obj3 = jsonObject.get("candidates");
            JsonArray jsonArray2 = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
            JsonElement jsonElement4 = jsonArray2 != null ? (JsonElement) CollectionsKt.firstOrNull((List) jsonArray2) : null;
            JsonObject jsonObject5 = jsonElement4 instanceof JsonObject ? (JsonObject) jsonElement4 : null;
            JsonElement jsonElement5 = jsonObject5 != null ? (JsonElement) jsonObject5.get((Object) "content") : null;
            JsonObject jsonObject6 = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
            JsonElement jsonElement6 = jsonObject6 != null ? (JsonElement) jsonObject6.get((Object) "parts") : null;
            JsonArray jsonArray3 = jsonElement6 instanceof JsonArray ? (JsonArray) jsonElement6 : null;
            if (jsonObject5 == null) {
                str = null;
            } else {
                Iterable<JsonElement> iterableEmptyList = jsonArray3;
                if (iterableEmptyList == null) {
                    iterableEmptyList = CollectionsKt.emptyList();
                }
                ArrayList arrayList2 = new ArrayList();
                for (JsonElement jsonElement7 : iterableEmptyList) {
                    JsonObject jsonObject7 = jsonElement7 instanceof JsonObject ? (JsonObject) jsonElement7 : null;
                    String str3 = jsonObject7 != null ? str(jsonObject7, "text") : null;
                    if (str3 != null) {
                        arrayList2.add(str3);
                    }
                }
                str = CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, null, 62, null);
            }
        }
        if (str != null) {
            return StringsKt.trim((CharSequence) str).toString();
        }
        throw new ModelError.BadResponse("no text field: " + StringsKt.take(body, 120), null, 2, null);
    }

    private final String str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final String base64(byte[] b) {
        String strEncodeToString = Base64.getEncoder().encodeToString(b);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r3.equals("mpeg") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r3.equals("mp4") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r3.equals("mp3") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r3.equals("m4a") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return "mp3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return "m4a";
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0031, code lost:
    
        if (r3.equals("x-m4a") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String formatOf(java.lang.String r4) {
        /*
            r3 = this;
            r3 = 47
            java.lang.String r0 = ""
            java.lang.String r3 = kotlin.text.StringsKt.substringAfter(r4, r3, r0)
            r4 = 0
            r0 = 2
            r1 = 59
            java.lang.String r3 = kotlin.text.StringsKt.substringBefore$default(r3, r1, r4, r0, r4)
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            java.lang.String r4 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            int r4 = r3.hashCode()
            java.lang.String r0 = "ogg"
            java.lang.String r1 = "mp3"
            java.lang.String r2 = "m4a"
            switch(r4) {
                case 106458: goto L69;
                case 108272: goto L60;
                case 108273: goto L57;
                case 109967: goto L50;
                case 3358085: goto L47;
                case 3418175: goto L3e;
                case 3645337: goto L34;
                case 112269573: goto L2a;
                default: goto L29;
            }
        L29:
            goto L72
        L2a:
            java.lang.String r4 = "x-m4a"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L70
            goto L72
        L34:
            java.lang.String r0 = "webm"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L75
            goto L72
        L3e:
            java.lang.String r4 = "opus"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L75
            goto L72
        L47:
            java.lang.String r4 = "mpeg"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L67
            goto L72
        L50:
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L75
            goto L72
        L57:
            java.lang.String r4 = "mp4"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L70
            goto L72
        L60:
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L67
            goto L72
        L67:
            r0 = r1
            goto L75
        L69:
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L70
            goto L72
        L70:
            r0 = r2
            goto L75
        L72:
            java.lang.String r0 = "wav"
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.Transcriber.formatOf(java.lang.String):java.lang.String");
    }

    /* JADX INFO: compiled from: Transcriber.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/Transcriber$Companion;", "", "<init>", "()V", "JSON", "Lokhttp3/MediaType;", "INSTRUCTION", "", "supports", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Transcriber.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProviderConfig.Kind.values().length];
                try {
                    iArr[ProviderConfig.Kind.OpenAiCompat.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProviderConfig.Kind.OpenAiResponses.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ProviderConfig.Kind.Gemini.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean supports(Provider p) {
            Intrinsics.checkNotNullParameter(p, "p");
            int i = WhenMappings.$EnumSwitchMapping$0[p.getKind().ordinal()];
            return (i == 1 || i == 2 || i == 3) && p.getSignIn() == null;
        }
    }
}
