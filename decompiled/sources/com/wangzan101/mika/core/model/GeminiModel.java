package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.usage.ModelHttpAttempts;
import com.wangzan101.mika.core.run.trace.TraceCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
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

/* JADX INFO: compiled from: GeminiModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BÆ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0010\u0012Q\b\u0002\u0010\u0011\u001aK\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010%\u001a\u00020\u0003H\u0002J2\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0*H\u0096@¢\u0006\u0002\u0010.JF\u0010/\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0*2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001901H\u0096@¢\u0006\u0002\u00102JD\u00103\u001a\u0002042\u0006\u0010(\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0*2\u0006\u00105\u001a\u0002062\b\b\u0002\u0010\u0015\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u00107J\"\u00108\u001a\u0002092\u0006\u0010\u0018\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u00010\u00032\u0006\u0010;\u001a\u00020\u0003H\u0002J\u0010\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0002J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020-H\u0002J\u0016\u0010D\u001a\u00020E2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J*\u0010F\u001a\b\u0012\u0004\u0012\u00020B0*2\u0006\u0010G\u001a\u00020+2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bH\u0002J\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020B0*2\u0006\u0010G\u001a\u00020+H\u0002J\u001a\u0010J\u001a\u0004\u0018\u00010B2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u000206H\u0002J\u0010\u0010N\u001a\u00020'2\u0006\u0010O\u001a\u00020\u0003H\u0002J\u0014\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010@\u001a\u0004\u0018\u00010?H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000RW\u0010\u0011\u001aK\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030=X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/wangzan101/mika/core/model/GeminiModel;", "Lcom/wangzan101/mika/core/model/StreamingChatModel;", "baseUrl", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "maxOutputTokens", "", "reasoningEffort", "keySupplier", "Lkotlin/Function0;", "onKeyRejected", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "key", "", "retryAfterMs", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/Capabilities;Lokhttp3/OkHttpClient;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "Ljava/lang/Integer;", "getName", "()Ljava/lang/String;", "endpoint", "streamEndpoint", "json", "Lkotlinx/serialization/json/Json;", "resolveKey", "complete", "Lcom/wangzan101/mika/core/model/ModelReply;", "system", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "tools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "Lokhttp3/Request;", "stream", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapError", "Lcom/wangzan101/mika/core/model/ModelError;", "retryAfter", "body", "rejectedKeys", "", "sanitize", "Lkotlinx/serialization/json/JsonElement;", "el", "toolJson", "Lkotlinx/serialization/json/JsonObject;", "t", "buildContents", "Lkotlinx/serialization/json/JsonArray;", "userParts", "m", "nameById", "modelParts", "modelPart", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/model/Part;", "first", "parse", "text", "parseUsage", "Lcom/wangzan101/mika/core/model/Usage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiModel implements StreamingChatModel {
    private final String apiKey;
    private final Capabilities capabilities;
    private final String endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final Function0<String> keySupplier;
    private final Integer maxOutputTokens;
    private final String model;
    private final Function3<String, Long, Integer, Unit> onKeyRejected;
    private final String reasoningEffort;
    private final Set<String> rejectedKeys;
    private final String streamEndpoint;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.GeminiModel", f = "GeminiModel.kt", i = {}, l = {55}, m = "complete", n = {}, s = {})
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
            return GeminiModel.this.complete(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$completeStreaming$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.GeminiModel", f = "GeminiModel.kt", i = {0, 0}, l = {66}, m = "completeStreaming", n = {"onText", "stream"}, s = {"L$0", "L$1"})
    static final class C13791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13791(Continuation<? super C13791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiModel.this.completeStreaming(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeminiModel(String baseUrl, String apiKey, String model, Capabilities capabilities, OkHttpClient http, Map<String, String> headers, Integer num, String str, Function0<String> function0, Function3<? super String, ? super Long, ? super Integer, Unit> function3) {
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
        this.maxOutputTokens = num;
        this.reasoningEffort = str;
        this.keySupplier = function0;
        this.onKeyRejected = function3;
        this.endpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/v1beta/models/" + model + ":generateContent";
        this.streamEndpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/v1beta/models/" + model + ":streamGenerateContent?alt=sse";
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.rejectedKeys = SetsKt.setOf((Object[]) new String[]{"additionalProperties", "$schema", "$id", "$defs"});
    }

    public /* synthetic */ GeminiModel(String str, String str2, String str3, Capabilities capabilities, OkHttpClient okHttpClient, Map map, Integer num, String str4, Function0 function0, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "https://generativelanguage.googleapis.com" : str, str2, str3, capabilities, okHttpClient, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : function0, (i & 512) != 0 ? null : function3);
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    public Capabilities getCapabilities() {
        return this.capabilities;
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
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

    /* JADX INFO: Access modifiers changed from: private */
    public final String resolveKey() {
        String strInvoke;
        Function0<String> function0 = this.keySupplier;
        if (function0 != null && (strInvoke = function0.invoke()) != null) {
            if (StringsKt.isBlank(strInvoke)) {
                strInvoke = null;
            }
            if (strInvoke != null) {
                return strInvoke;
            }
        }
        return this.apiKey;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$complete$2, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<String> {
        AnonymousClass2(Object obj) {
            super(0, obj, GeminiModel.class, "resolveKey", "resolveKey()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((GeminiModel) this.receiver).resolveKey();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$complete$3, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/RawResponse;", "key", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.GeminiModel$complete$3", f = "GeminiModel.kt", i = {}, l = {CapsuleController.PILL_DP, CapsuleController.PILL_DP}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<String, Continuation<? super RawResponse>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = GeminiModel.this.new AnonymousClass3(this.$system, this.$messages, this.$tools, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super RawResponse> continuation) {
            return ((AnonymousClass3) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ModelError.IllegalHeader {
            HttpSupport httpSupport;
            OkHttpClient okHttpClient;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    okHttpClient = (OkHttpClient) this.L$1;
                    httpSupport = (HttpSupport) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            HttpSupport httpSupport2 = HttpSupport.INSTANCE;
            OkHttpClient okHttpClient2 = GeminiModel.this.http;
            GeminiModel geminiModel = GeminiModel.this;
            String str2 = this.$system;
            List<Message> list = this.$messages;
            List<ToolSpec> list2 = this.$tools;
            if (str == null) {
                str = "";
            }
            this.L$0 = httpSupport2;
            this.L$1 = okHttpClient2;
            this.label = 1;
            obj = geminiModel.request(str2, list, list2, false, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            httpSupport = httpSupport2;
            okHttpClient = okHttpClient2;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            obj = httpSupport.execute(okHttpClient, (Request) obj, this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.model.ChatModel
    public Object complete(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) throws ModelError {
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
        Object objRequestWithKeyRotation = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRequestWithKeyRotation);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
            Function3<String, Long, Integer, Unit> function3 = this.onKeyRejected;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(str, list, list2, null);
            anonymousClass1.label = 1;
            objRequestWithKeyRotation = KeyRotationKt.requestWithKeyRotation(anonymousClass2, function3, anonymousClass3, anonymousClass1);
            if (objRequestWithKeyRotation == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequestWithKeyRotation);
        }
        RawResponse rawResponse = (RawResponse) objRequestWithKeyRotation;
        int status = rawResponse.getStatus();
        String retryAfter = rawResponse.getRetryAfter();
        String body = rawResponse.getBody();
        if (200 > status || status >= 300) {
            throw mapError(status, retryAfter, body);
        }
        return parse(body);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.wangzan101.mika.core.model.GeminiStream] */
    @Override // com.wangzan101.mika.core.model.StreamingChatModel
    public Object completeStreaming(String str, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) throws ModelError {
        C13791 c13791;
        Function1<? super String, Unit> function2;
        Ref.ObjectRef objectRef;
        if (continuation instanceof C13791) {
            c13791 = (C13791) continuation;
            if ((c13791.label & Integer.MIN_VALUE) != 0) {
                c13791.label -= Integer.MIN_VALUE;
            } else {
                c13791 = new C13791(continuation);
            }
        } else {
            c13791 = new C13791(continuation);
        }
        C13791 c13792 = c13791;
        Object objRequestWithKeyRotation = c13792.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13792.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRequestWithKeyRotation);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = new GeminiStream(function1, new GeminiModel$completeStreaming$stream$1(this), new GeminiModel$completeStreaming$stream$2(this));
            C13802 c13802 = new C13802(this);
            Function3<String, Long, Integer, Unit> function3 = this.onKeyRejected;
            C13813 c13813 = new C13813(objectRef2, function1, this, str, list, list2, null);
            c13792.L$0 = function1;
            c13792.L$1 = objectRef2;
            c13792.label = 1;
            objRequestWithKeyRotation = KeyRotationKt.requestWithKeyRotation(c13802, function3, c13813, c13792);
            if (objRequestWithKeyRotation == coroutine_suspended) {
                return coroutine_suspended;
            }
            function2 = function1;
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) c13792.L$1;
            function2 = (Function1) c13792.L$0;
            ResultKt.throwOnFailure(objRequestWithKeyRotation);
        }
        RawResponse rawResponse = (RawResponse) objRequestWithKeyRotation;
        int status = rawResponse.getStatus();
        String retryAfter = rawResponse.getRetryAfter();
        String body = rawResponse.getBody();
        if (200 > status || status >= 300) {
            throw mapError(status, retryAfter, body);
        }
        if (body.length() > 0) {
            ModelReply modelReply = parse(body);
            List<Part> parts = modelReply.getParts();
            ArrayList arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return GeminiModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj2);
                }
            }, 30, null);
            if (strJoinToString$default.length() <= 0) {
                strJoinToString$default = null;
            }
            if (strJoinToString$default != null) {
                function2.invoke(strJoinToString$default);
            }
            return modelReply;
        }
        return ((GeminiStream) objectRef.element).finish();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$completeStreaming$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C13802 extends FunctionReferenceImpl implements Function0<String> {
        C13802(Object obj) {
            super(0, obj, GeminiModel.class, "resolveKey", "resolveKey()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((GeminiModel) this.receiver).resolveKey();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$completeStreaming$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/RawResponse;", "key", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.GeminiModel$completeStreaming$3", f = "GeminiModel.kt", i = {}, l = {68, 68}, m = "invokeSuspend", n = {}, s = {})
    static final class C13813 extends SuspendLambda implements Function2<String, Continuation<? super RawResponse>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ Function1<String, Unit> $onText;
        final /* synthetic */ Ref.ObjectRef<GeminiStream> $stream;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ GeminiModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C13813(Ref.ObjectRef<GeminiStream> objectRef, Function1<? super String, Unit> function1, GeminiModel geminiModel, String str, List<Message> list, List<ToolSpec> list2, Continuation<? super C13813> continuation) {
            super(2, continuation);
            this.$stream = objectRef;
            this.$onText = function1;
            this.this$0 = geminiModel;
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13813 c13813 = new C13813(this.$stream, this.$onText, this.this$0, this.$system, this.$messages, this.$tools, continuation);
            c13813.L$0 = obj;
            return c13813;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super RawResponse> continuation) {
            return ((C13813) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$completeStreaming$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: GeminiModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, ModelReply> {
            AnonymousClass1(Object obj) {
                super(1, obj, GeminiModel.class, "parse", "parse(Ljava/lang/String;)Lcom/wangzan101/mika/core/model/ModelReply;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final ModelReply invoke(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((GeminiModel) this.receiver).parse(p0);
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$completeStreaming$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: GeminiModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<JsonElement, Usage> {
            AnonymousClass2(Object obj) {
                super(1, obj, GeminiModel.class, "parseUsage", "parseUsage(Lkotlinx/serialization/json/JsonElement;)Lcom/wangzan101/mika/core/model/Usage;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Usage invoke(JsonElement jsonElement) {
                return ((GeminiModel) this.receiver).parseUsage(jsonElement);
            }
        }

        /* JADX WARN: Type inference failed for: r4v0, types: [T, com.wangzan101.mika.core.model.GeminiStream] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ModelError.IllegalHeader, ModelError.Proxy {
            HttpSupport httpSupport;
            OkHttpClient okHttpClient;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    okHttpClient = (OkHttpClient) this.L$1;
                    httpSupport = (HttpSupport) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.$stream.element = new GeminiStream(this.$onText, new AnonymousClass1(this.this$0), new AnonymousClass2(this.this$0));
            HttpSupport httpSupport2 = HttpSupport.INSTANCE;
            OkHttpClient okHttpClient2 = this.this$0.http;
            GeminiModel geminiModel = this.this$0;
            String str2 = this.$system;
            List<Message> list = this.$messages;
            List<ToolSpec> list2 = this.$tools;
            if (str == null) {
                str = "";
            }
            this.L$0 = httpSupport2;
            this.L$1 = okHttpClient2;
            this.label = 1;
            obj = geminiModel.request(str2, list, list2, true, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            httpSupport = httpSupport2;
            okHttpClient = okHttpClient2;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            obj = httpSupport.stream(okHttpClient, (Request) obj, new C02073(this.$stream.element), this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.model.GeminiModel$completeStreaming$3$3, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: GeminiModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class C02073 extends FunctionReferenceImpl implements Function1<String, Boolean> {
            C02073(Object obj) {
                super(1, obj, GeminiStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return Boolean.valueOf(((GeminiStream) this.receiver).accept(p0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$3$lambda$2(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    static /* synthetic */ Object request$default(GeminiModel geminiModel, String str, List list, List list2, boolean z, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = geminiModel.resolveKey();
        }
        return geminiModel.request(str, list, list2, z, str2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object request(String str, List<Message> list, List<ToolSpec> list2, boolean z, String str2, Continuation<? super Request> continuation) throws ModelError.IllegalHeader {
        List listListOf = CollectionsKt.listOf(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Message) obj).getRole() == Role.System) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            List<Part> parts = ((Message) it.next()).getParts();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : parts) {
                if (obj2 instanceof Part.Text) {
                    arrayList4.add(obj2);
                }
            }
            arrayList3.add(CollectionsKt.joinToString$default(arrayList4, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return GeminiModel.request$lambda$6$lambda$5((Part.Text) obj3);
                }
            }, 30, null));
        }
        List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList3);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : listPlus) {
            if (!StringsKt.isBlank((String) obj3)) {
                arrayList5.add(obj3);
            }
        }
        final String strJoinToString$default = CollectionsKt.joinToString$default(arrayList5, "\n\n", null, null, 0, null, null, 62, null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (!StringsKt.isBlank(strJoinToString$default)) {
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "systemInstruction", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return GeminiModel.request$lambda$19$lambda$10(strJoinToString$default, (JsonObjectBuilder) obj4);
                }
            });
        }
        if (!list2.isEmpty()) {
            JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonArrayBuilder jsonArrayBuilder2 = new JsonArrayBuilder();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                jsonArrayBuilder2.add(toolJson((ToolSpec) it2.next()));
            }
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder2.put("functionDeclarations", jsonArrayBuilder2.build());
            jsonArrayBuilder.add(jsonObjectBuilder2.build());
            Unit unit2 = Unit.INSTANCE;
            jsonObjectBuilder.put("tools", jsonArrayBuilder.build());
        }
        jsonObjectBuilder.put("contents", buildContents(list));
        if (this.maxOutputTokens != null || this.reasoningEffort != null) {
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "generationConfig", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return GeminiModel.request$lambda$19$lambda$18(this.f$0, (JsonObjectBuilder) obj4);
                }
            });
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Request.Builder builderHeaderOrReject = ApiKeyTextKt.headerOrReject(ClientHeadersKt.withHeaders(new Request.Builder().url(z ? this.streamEndpoint : this.endpoint), this.headers), "x-goog-api-key", str2);
        InferenceProtocol inferenceProtocol = InferenceProtocol.Gemini;
        CoroutineContext context = continuation.getContext();
        if (context.get(TraceCall.INSTANCE) != null || context.get(ModelHttpAttempts.INSTANCE) != null) {
            builderHeaderOrReject.tag(InferenceRequest.class, new InferenceRequest(inferenceProtocol, jsonObjectBuild, inferenceProtocol.getProvider()));
        }
        return builderHeaderOrReject.post(RequestBody.INSTANCE.create(jsonObjectBuild.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence request$lambda$6$lambda$5(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$19$lambda$10(final String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonArray(putJsonObject, "parts", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiModel.request$lambda$19$lambda$10$lambda$9(str, (JsonArrayBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$19$lambda$18(GeminiModel geminiModel, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        Integer num = geminiModel.maxOutputTokens;
        if (num != null) {
            JsonElementBuildersKt.put(putJsonObject, "maxOutputTokens", Integer.valueOf(num.intValue()));
        }
        final String str = geminiModel.reasoningEffort;
        if (str != null) {
            JsonElementBuildersKt.putJsonObject(putJsonObject, "thinkingConfig", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiModel.request$lambda$19$lambda$18$lambda$17$lambda$16(str, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$19$lambda$18$lambda$17$lambda$16(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        if (Intrinsics.areEqual(str, ProviderStore.USE_NONE)) {
            JsonElementBuildersKt.put(putJsonObject, "thinkingBudget", (Number) 0);
        } else {
            JsonElementBuildersKt.put(putJsonObject, "includeThoughts", (Boolean) true);
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            JsonElementBuildersKt.put(putJsonObject, "thinkingLevel", upperCase);
        }
        return Unit.INSTANCE;
    }

    private final ModelError mapError(int status, String retryAfter, String body) {
        return ModelHttp.INSTANCE.geminiError(status, retryAfter, body, this.model);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final JsonElement sanitize(JsonElement el) {
        JsonElement jsonElementSanitize;
        if (!(el instanceof JsonObject)) {
            if (!(el instanceof JsonArray)) {
                return el;
            }
            Iterable iterable = (Iterable) el;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(sanitize((JsonElement) it.next()));
            }
            return new JsonArray(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) el).entrySet()) {
            if (!this.rejectedKeys.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key = entry2.getKey();
            String str = (String) entry2.getKey();
            JsonElement jsonElement = (JsonElement) entry2.getValue();
            if (Intrinsics.areEqual(str, "properties") && (jsonElement instanceof JsonObject)) {
                Map map = (Map) jsonElement;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                for (Map.Entry entry3 : map.entrySet()) {
                    linkedHashMap4.put(entry3.getKey(), sanitize((JsonElement) entry3.getValue()));
                }
                jsonElementSanitize = new JsonObject(linkedHashMap4);
            } else {
                jsonElementSanitize = sanitize(jsonElement);
            }
            linkedHashMap3.put(key, jsonElementSanitize);
        }
        return new JsonObject(linkedHashMap3);
    }

    private final JsonArray buildContents(List<Message> messages) {
        HashMap map = new HashMap();
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            List<Part> parts = ((Message) it.next()).getParts();
            ArrayList<Part.ToolCall> arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.ToolCall) {
                    arrayList.add(obj);
                }
            }
            for (Part.ToolCall toolCall : arrayList) {
                map.put(toolCall.getId(), toolCall.getName());
            }
        }
        ArrayList<Pair> arrayList2 = new ArrayList();
        for (Message message : messages) {
            if (message.getRole() != Role.System) {
                String str = message.getRole() == Role.Assistant ? ProviderStore.USE_MODEL : "user";
                List<JsonObject> listModelParts = Intrinsics.areEqual(str, ProviderStore.USE_MODEL) ? modelParts(message) : userParts(message, map);
                if (!listModelParts.isEmpty()) {
                    Pair pair = (Pair) CollectionsKt.lastOrNull((List) arrayList2);
                    if (Intrinsics.areEqual(pair != null ? (String) pair.getFirst() : null, str)) {
                        CollectionsKt.addAll((Collection) ((Pair) CollectionsKt.last((List) arrayList2)).getSecond(), listModelParts);
                    } else {
                        arrayList2.add(TuplesKt.to(str, CollectionsKt.toMutableList((Collection) listModelParts)));
                    }
                }
            }
        }
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (Pair pair2 : arrayList2) {
            String str2 = (String) pair2.component1();
            List list = (List) pair2.component2();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, str2);
            jsonObjectBuilder.put("parts", new JsonArray(list));
            jsonArrayBuilder.add(jsonObjectBuilder.build());
        }
        return jsonArrayBuilder.build();
    }

    private final List<JsonObject> userParts(Message m, final Map<String, String> nameById) {
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (obj instanceof Part.ToolResult) {
                arrayList.add(obj);
            }
        }
        ArrayList<Part.ToolResult> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (final Part.ToolResult toolResult : arrayList2) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "functionResponse", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return GeminiModel.userParts$lambda$34$lambda$33$lambda$32(nameById, toolResult, (JsonObjectBuilder) obj2);
                }
            });
            arrayList3.add(jsonObjectBuilder.build());
        }
        ArrayList arrayList4 = arrayList3;
        List<Part> parts2 = m.getParts();
        ArrayList arrayList5 = new ArrayList();
        for (final Part part : parts2) {
            JsonObject jsonObjectBuild = null;
            if (part instanceof Part.Text) {
                Part.Text text = (Part.Text) part;
                if (text.getText().length() != 0) {
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "text", text.getText());
                    jsonObjectBuild = jsonObjectBuilder2.build();
                }
            } else {
                boolean z = part instanceof Part.Image;
                if (z && getCapabilities().getVision()) {
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder3, "inlineData", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return GeminiModel.userParts$lambda$39$lambda$37$lambda$36(part, (JsonObjectBuilder) obj2);
                        }
                    });
                    jsonObjectBuild = jsonObjectBuilder3.build();
                } else if (z) {
                    JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder4, "text", ResponsesModel.IMAGE_OMITTED);
                    jsonObjectBuild = jsonObjectBuilder4.build();
                }
            }
            if (jsonObjectBuild != null) {
                arrayList5.add(jsonObjectBuild);
            }
        }
        return CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userParts$lambda$34$lambda$33$lambda$32(Map map, final Part.ToolResult toolResult, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        String callId = (String) map.get(toolResult.getCallId());
        if (callId == null) {
            callId = toolResult.getCallId();
        }
        JsonElementBuildersKt.put(putJsonObject, "name", callId);
        JsonElementBuildersKt.putJsonObject(putJsonObject, "response", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiModel.userParts$lambda$34$lambda$33$lambda$32$lambda$31(toolResult, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userParts$lambda$34$lambda$33$lambda$32$lambda$31(Part.ToolResult toolResult, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "content", toolResult.getContent());
        if (toolResult.isError()) {
            JsonElementBuildersKt.put(putJsonObject, "is_error", (Boolean) true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userParts$lambda$39$lambda$37$lambda$36(Part part, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        Part.Image image = (Part.Image) part;
        JsonElementBuildersKt.put(putJsonObject, "mimeType", image.getMime());
        JsonElementBuildersKt.put(putJsonObject, McpCategory.DATA, image.getPngBase64());
        return Unit.INSTANCE;
    }

    private final List<JsonObject> modelParts(Message m) {
        Object next;
        Iterator<T> it = m.getParts().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Part) next) instanceof Part.ToolCall));
        Part part = (Part) next;
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList();
        for (Part part2 : parts) {
            JsonObject jsonObjectModelPart = modelPart(part2, part2 == part);
            if (jsonObjectModelPart != null) {
                arrayList.add(jsonObjectModelPart);
            }
        }
        return arrayList;
    }

    private final JsonObject modelPart(final Part p, boolean first) {
        String str = null;
        if (p instanceof Part.Text) {
            Part.Text text = (Part.Text) p;
            if (text.getText().length() == 0) {
                return null;
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", text.getText());
            return jsonObjectBuilder.build();
        }
        if (!(p instanceof Part.ToolCall)) {
            return null;
        }
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        String opaque = ((Part.ToolCall) p).getOpaque();
        if (opaque != null) {
            str = opaque;
        } else if (first) {
            str = GeminiModelKt.SKIP_SIGNATURE;
        }
        if (str != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder2, "thoughtSignature", str);
        }
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder2, "functionCall", new Function1() { // from class: com.wangzan101.mika.core.model.GeminiModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiModel.modelPart$lambda$46$lambda$45(p, this, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder2.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit modelPart$lambda$46$lambda$45(Part part, GeminiModel geminiModel, JsonObjectBuilder putJsonObject) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "name", ((Part.ToolCall) part).getName());
        try {
            jsonObject = JsonElementKt.getJsonObject(geminiModel.json.parseToJsonElement(((Part.ToolCall) part).getArgsJson()));
        } catch (Exception unused) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        putJsonObject.put("args", jsonObject);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:137:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0220 A[Catch: Exception -> 0x0260, ModelError -> 0x0277, TryCatch #2 {ModelError -> 0x0277, Exception -> 0x0260, blocks: (B:3:0x0002, B:5:0x0019, B:8:0x001f, B:10:0x0029, B:12:0x002d, B:15:0x0033, B:18:0x003b, B:20:0x0046, B:22:0x004c, B:24:0x0056, B:26:0x005c, B:28:0x006d, B:32:0x0074, B:34:0x007e, B:36:0x0084, B:37:0x008b, B:39:0x0091, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00b9, B:51:0x00c1, B:53:0x00cb, B:56:0x00d1, B:58:0x00d7, B:60:0x00e1, B:63:0x00e7, B:66:0x010a, B:68:0x0114, B:71:0x011a, B:73:0x0120, B:75:0x012f, B:76:0x013a, B:65:0x00ed, B:77:0x0148, B:78:0x014f, B:79:0x0150, B:81:0x0155, B:84:0x015d, B:86:0x0167, B:89:0x016d, B:92:0x017d, B:93:0x018a, B:95:0x0198, B:97:0x019f, B:105:0x01be, B:107:0x01c8, B:110:0x01ce, B:112:0x01d4, B:113:0x01d8, B:142:0x022b, B:144:0x0233, B:149:0x0240, B:145:0x0236, B:115:0x01dc, B:138:0x0220, B:139:0x0223, B:140:0x0228, B:118:0x01e5, B:121:0x01ee, B:124:0x01f7, B:125:0x01fa, B:128:0x0203, B:131:0x020c, B:134:0x0215, B:147:0x023b, B:148:0x023e, B:100:0x01aa, B:101:0x01ae, B:103:0x01b4, B:151:0x0252, B:152:0x0259, B:153:0x025a, B:154:0x025f), top: B:163:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0223 A[Catch: Exception -> 0x0260, ModelError -> 0x0277, TryCatch #2 {ModelError -> 0x0277, Exception -> 0x0260, blocks: (B:3:0x0002, B:5:0x0019, B:8:0x001f, B:10:0x0029, B:12:0x002d, B:15:0x0033, B:18:0x003b, B:20:0x0046, B:22:0x004c, B:24:0x0056, B:26:0x005c, B:28:0x006d, B:32:0x0074, B:34:0x007e, B:36:0x0084, B:37:0x008b, B:39:0x0091, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00b9, B:51:0x00c1, B:53:0x00cb, B:56:0x00d1, B:58:0x00d7, B:60:0x00e1, B:63:0x00e7, B:66:0x010a, B:68:0x0114, B:71:0x011a, B:73:0x0120, B:75:0x012f, B:76:0x013a, B:65:0x00ed, B:77:0x0148, B:78:0x014f, B:79:0x0150, B:81:0x0155, B:84:0x015d, B:86:0x0167, B:89:0x016d, B:92:0x017d, B:93:0x018a, B:95:0x0198, B:97:0x019f, B:105:0x01be, B:107:0x01c8, B:110:0x01ce, B:112:0x01d4, B:113:0x01d8, B:142:0x022b, B:144:0x0233, B:149:0x0240, B:145:0x0236, B:115:0x01dc, B:138:0x0220, B:139:0x0223, B:140:0x0228, B:118:0x01e5, B:121:0x01ee, B:124:0x01f7, B:125:0x01fa, B:128:0x0203, B:131:0x020c, B:134:0x0215, B:147:0x023b, B:148:0x023e, B:100:0x01aa, B:101:0x01ae, B:103:0x01b4, B:151:0x0252, B:152:0x0259, B:153:0x025a, B:154:0x025f), top: B:163:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x022b A[Catch: Exception -> 0x0260, ModelError -> 0x0277, TryCatch #2 {ModelError -> 0x0277, Exception -> 0x0260, blocks: (B:3:0x0002, B:5:0x0019, B:8:0x001f, B:10:0x0029, B:12:0x002d, B:15:0x0033, B:18:0x003b, B:20:0x0046, B:22:0x004c, B:24:0x0056, B:26:0x005c, B:28:0x006d, B:32:0x0074, B:34:0x007e, B:36:0x0084, B:37:0x008b, B:39:0x0091, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00b9, B:51:0x00c1, B:53:0x00cb, B:56:0x00d1, B:58:0x00d7, B:60:0x00e1, B:63:0x00e7, B:66:0x010a, B:68:0x0114, B:71:0x011a, B:73:0x0120, B:75:0x012f, B:76:0x013a, B:65:0x00ed, B:77:0x0148, B:78:0x014f, B:79:0x0150, B:81:0x0155, B:84:0x015d, B:86:0x0167, B:89:0x016d, B:92:0x017d, B:93:0x018a, B:95:0x0198, B:97:0x019f, B:105:0x01be, B:107:0x01c8, B:110:0x01ce, B:112:0x01d4, B:113:0x01d8, B:142:0x022b, B:144:0x0233, B:149:0x0240, B:145:0x0236, B:115:0x01dc, B:138:0x0220, B:139:0x0223, B:140:0x0228, B:118:0x01e5, B:121:0x01ee, B:124:0x01f7, B:125:0x01fa, B:128:0x0203, B:131:0x020c, B:134:0x0215, B:147:0x023b, B:148:0x023e, B:100:0x01aa, B:101:0x01ae, B:103:0x01b4, B:151:0x0252, B:152:0x0259, B:153:0x025a, B:154:0x025f), top: B:163:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0236 A[Catch: Exception -> 0x0260, ModelError -> 0x0277, TryCatch #2 {ModelError -> 0x0277, Exception -> 0x0260, blocks: (B:3:0x0002, B:5:0x0019, B:8:0x001f, B:10:0x0029, B:12:0x002d, B:15:0x0033, B:18:0x003b, B:20:0x0046, B:22:0x004c, B:24:0x0056, B:26:0x005c, B:28:0x006d, B:32:0x0074, B:34:0x007e, B:36:0x0084, B:37:0x008b, B:39:0x0091, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00b9, B:51:0x00c1, B:53:0x00cb, B:56:0x00d1, B:58:0x00d7, B:60:0x00e1, B:63:0x00e7, B:66:0x010a, B:68:0x0114, B:71:0x011a, B:73:0x0120, B:75:0x012f, B:76:0x013a, B:65:0x00ed, B:77:0x0148, B:78:0x014f, B:79:0x0150, B:81:0x0155, B:84:0x015d, B:86:0x0167, B:89:0x016d, B:92:0x017d, B:93:0x018a, B:95:0x0198, B:97:0x019f, B:105:0x01be, B:107:0x01c8, B:110:0x01ce, B:112:0x01d4, B:113:0x01d8, B:142:0x022b, B:144:0x0233, B:149:0x0240, B:145:0x0236, B:115:0x01dc, B:138:0x0220, B:139:0x0223, B:140:0x0228, B:118:0x01e5, B:121:0x01ee, B:124:0x01f7, B:125:0x01fa, B:128:0x0203, B:131:0x020c, B:134:0x0215, B:147:0x023b, B:148:0x023e, B:100:0x01aa, B:101:0x01ae, B:103:0x01b4, B:151:0x0252, B:152:0x0259, B:153:0x025a, B:154:0x025f), top: B:163:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x023b A[Catch: Exception -> 0x0260, ModelError -> 0x0277, TryCatch #2 {ModelError -> 0x0277, Exception -> 0x0260, blocks: (B:3:0x0002, B:5:0x0019, B:8:0x001f, B:10:0x0029, B:12:0x002d, B:15:0x0033, B:18:0x003b, B:20:0x0046, B:22:0x004c, B:24:0x0056, B:26:0x005c, B:28:0x006d, B:32:0x0074, B:34:0x007e, B:36:0x0084, B:37:0x008b, B:39:0x0091, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00b9, B:51:0x00c1, B:53:0x00cb, B:56:0x00d1, B:58:0x00d7, B:60:0x00e1, B:63:0x00e7, B:66:0x010a, B:68:0x0114, B:71:0x011a, B:73:0x0120, B:75:0x012f, B:76:0x013a, B:65:0x00ed, B:77:0x0148, B:78:0x014f, B:79:0x0150, B:81:0x0155, B:84:0x015d, B:86:0x0167, B:89:0x016d, B:92:0x017d, B:93:0x018a, B:95:0x0198, B:97:0x019f, B:105:0x01be, B:107:0x01c8, B:110:0x01ce, B:112:0x01d4, B:113:0x01d8, B:142:0x022b, B:144:0x0233, B:149:0x0240, B:145:0x0236, B:115:0x01dc, B:138:0x0220, B:139:0x0223, B:140:0x0228, B:118:0x01e5, B:121:0x01ee, B:124:0x01f7, B:125:0x01fa, B:128:0x0203, B:131:0x020c, B:134:0x0215, B:147:0x023b, B:148:0x023e, B:100:0x01aa, B:101:0x01ae, B:103:0x01b4, B:151:0x0252, B:152:0x0259, B:153:0x025a, B:154:0x025f), top: B:163:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x023e A[Catch: Exception -> 0x0260, ModelError -> 0x0277, TryCatch #2 {ModelError -> 0x0277, Exception -> 0x0260, blocks: (B:3:0x0002, B:5:0x0019, B:8:0x001f, B:10:0x0029, B:12:0x002d, B:15:0x0033, B:18:0x003b, B:20:0x0046, B:22:0x004c, B:24:0x0056, B:26:0x005c, B:28:0x006d, B:32:0x0074, B:34:0x007e, B:36:0x0084, B:37:0x008b, B:39:0x0091, B:41:0x00a5, B:43:0x00a9, B:45:0x00b3, B:48:0x00b9, B:51:0x00c1, B:53:0x00cb, B:56:0x00d1, B:58:0x00d7, B:60:0x00e1, B:63:0x00e7, B:66:0x010a, B:68:0x0114, B:71:0x011a, B:73:0x0120, B:75:0x012f, B:76:0x013a, B:65:0x00ed, B:77:0x0148, B:78:0x014f, B:79:0x0150, B:81:0x0155, B:84:0x015d, B:86:0x0167, B:89:0x016d, B:92:0x017d, B:93:0x018a, B:95:0x0198, B:97:0x019f, B:105:0x01be, B:107:0x01c8, B:110:0x01ce, B:112:0x01d4, B:113:0x01d8, B:142:0x022b, B:144:0x0233, B:149:0x0240, B:145:0x0236, B:115:0x01dc, B:138:0x0220, B:139:0x0223, B:140:0x0228, B:118:0x01e5, B:121:0x01ee, B:124:0x01f7, B:125:0x01fa, B:128:0x0203, B:131:0x020c, B:134:0x0215, B:147:0x023b, B:148:0x023e, B:100:0x01aa, B:101:0x01ae, B:103:0x01b4, B:151:0x0252, B:152:0x0259, B:153:0x025a, B:154:0x025f), top: B:163:0x0002 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ModelReply parse(String text) throws ModelError {
        JsonArray jsonArray;
        JsonElement jsonElement;
        JsonObject jsonObject;
        int i;
        StopReason stopReason;
        JsonElement jsonElement2;
        JsonArray jsonArray2;
        String contentOrNull;
        String contentOrNull2;
        try {
            JsonObject jsonObject2 = JsonElementKt.getJsonObject(this.json.parseToJsonElement(text));
            Object obj = jsonObject2.get((Object) "promptFeedback");
            JsonObject jsonObject3 = obj instanceof JsonObject ? (JsonObject) obj : null;
            JsonElement jsonElement3 = jsonObject3 != null ? (JsonElement) jsonObject3.get((Object) "blockReason") : null;
            JsonPrimitive jsonPrimitive = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
            if ((jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null) != null) {
                throw new ModelError.ContentRefused();
            }
            JsonElement jsonElement4 = (JsonElement) jsonObject2.get((Object) "candidates");
            if (jsonElement4 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement4)) == null || (jsonElement = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray)) == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement)) == null) {
                throw new ModelError.BadResponse("缺少 candidates", null, 2, null);
            }
            ArrayList arrayList = new ArrayList();
            Object obj2 = jsonObject.get((Object) "content");
            JsonObject jsonObject4 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            boolean z = true;
            if (jsonObject4 == null || (jsonElement2 = (JsonElement) jsonObject4.get((Object) "parts")) == null || (jsonArray2 = JsonElementKt.getJsonArray(jsonElement2)) == null) {
                i = 0;
            } else {
                Iterator<JsonElement> it = jsonArray2.iterator();
                i = 0;
                while (it.hasNext()) {
                    JsonObject jsonObject5 = JsonElementKt.getJsonObject(it.next());
                    Object obj3 = jsonObject5.get((Object) "functionCall");
                    JsonObject jsonObject6 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                    Object obj4 = jsonObject5.get((Object) "text");
                    JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    String contentOrNull3 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                    if (jsonObject6 != null) {
                        Object obj5 = jsonObject6.get((Object) "name");
                        JsonPrimitive jsonPrimitive3 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                        if (jsonPrimitive3 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                            throw new ModelError.BadResponse("functionCall 缺少 name", null, 2, null);
                        }
                        Object obj6 = jsonObject6.get((Object) "id");
                        JsonPrimitive jsonPrimitive4 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                        if (jsonPrimitive4 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null) {
                            contentOrNull2 = "gemini-" + i + "-" + contentOrNull;
                        }
                        Object obj7 = jsonObject5.get((Object) "thoughtSignature");
                        JsonPrimitive jsonPrimitive5 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                        String contentOrNull4 = jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null;
                        ArrayList arrayList2 = arrayList;
                        JsonObject jsonObject7 = (JsonElement) jsonObject6.get((Object) "args");
                        if (jsonObject7 == null) {
                            jsonObject7 = new JsonObject(MapsKt.emptyMap());
                        }
                        arrayList2.add(new Part.ToolCall(contentOrNull2, contentOrNull, jsonObject7.toString(), contentOrNull4));
                        i++;
                    } else {
                        String str = contentOrNull3;
                        if (str != null && str.length() != 0) {
                            Object obj8 = jsonObject5.get((Object) "thought");
                            JsonPrimitive jsonPrimitive6 = obj8 instanceof JsonPrimitive ? (JsonPrimitive) obj8 : null;
                            if (jsonPrimitive6 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive6), (Object) true) : false) {
                                arrayList.add(new Part.Thinking(contentOrNull3, (String) null, 2, (DefaultConstructorMarker) null));
                            } else {
                                arrayList.add(new Part.Text(contentOrNull3));
                            }
                        }
                    }
                }
            }
            ArrayList arrayList3 = arrayList;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                do {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                } while (((Part) it2.next()) instanceof Part.Thinking);
            } else {
                z = false;
                break;
            }
            Object obj9 = jsonObject.get((Object) "finishReason");
            JsonPrimitive jsonPrimitive7 = obj9 instanceof JsonPrimitive ? (JsonPrimitive) obj9 : null;
            String contentOrNull5 = jsonPrimitive7 != null ? JsonElementKt.getContentOrNull(jsonPrimitive7) : null;
            if (contentOrNull5 != null) {
                switch (contentOrNull5.hashCode()) {
                    case -1856564526:
                        if (contentOrNull5.equals("SAFETY")) {
                            if (!z) {
                                throw new ModelError.ContentRefused();
                            }
                            stopReason = StopReason.Other;
                        } else if (i > 0 && contentOrNull5.length() > 0) {
                            stopReason = StopReason.ToolUse;
                        } else {
                            stopReason = StopReason.Other;
                        }
                        break;
                    case -635210101:
                        if (contentOrNull5.equals("BLOCKLIST")) {
                            if (!z) {
                                throw new ModelError.ContentRefused();
                            }
                            stopReason = StopReason.Other;
                        } else if (i > 0) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.Other;
                        }
                        break;
                    case 2551869:
                        if (contentOrNull5.equals("SPII")) {
                            if (!z) {
                                throw new ModelError.ContentRefused();
                            }
                            stopReason = StopReason.Other;
                        } else if (i > 0) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.Other;
                        }
                        break;
                    case 2555906:
                        if (!contentOrNull5.equals("STOP")) {
                            if (i > 0) {
                                stopReason = StopReason.Other;
                            } else {
                                stopReason = StopReason.Other;
                            }
                        } else if (i <= 0) {
                            stopReason = StopReason.EndTurn;
                        } else {
                            stopReason = StopReason.ToolUse;
                        }
                        break;
                    case 170006773:
                        if (contentOrNull5.equals("MAX_TOKENS")) {
                            stopReason = StopReason.MaxTokens;
                        } else if (i > 0) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.Other;
                        }
                        break;
                    case 245375514:
                        if (contentOrNull5.equals("RECITATION")) {
                            if (!z) {
                                throw new ModelError.ContentRefused();
                            }
                            stopReason = StopReason.Other;
                        } else if (i > 0) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.Other;
                        }
                        break;
                    case 1115519960:
                        if (contentOrNull5.equals("PROHIBITED_CONTENT")) {
                            if (!z) {
                                throw new ModelError.ContentRefused();
                            }
                            stopReason = StopReason.Other;
                        } else if (i > 0) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.Other;
                        }
                        break;
                    default:
                        if (i > 0) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.Other;
                        }
                        break;
                }
            } else if (i <= 0) {
                stopReason = StopReason.ToolUse;
            } else {
                stopReason = StopReason.EndTurn;
            }
            return new ModelReply(arrayList, stopReason, parseUsage((JsonElement) jsonObject2.get((Object) "usageMetadata")));
        } catch (ModelError e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            throw new ModelError.BadResponse(StringsKt.take(message, 200), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Usage parseUsage(JsonElement el) {
        Integer usage$n;
        JsonObject jsonObject = el instanceof JsonObject ? (JsonObject) el : null;
        if (jsonObject == null || (usage$n = parseUsage$n(jsonObject, "promptTokenCount")) == null) {
            return null;
        }
        int iIntValue = usage$n.intValue();
        Integer usage$n2 = parseUsage$n(jsonObject, "thoughtsTokenCount");
        int iIntValue2 = usage$n2 != null ? usage$n2.intValue() : 0;
        Integer usage$n3 = parseUsage$n(jsonObject, "cachedContentTokenCount");
        Integer usage$n4 = parseUsage$n(jsonObject, "candidatesTokenCount");
        return new Usage(iIntValue, (usage$n4 != null ? usage$n4.intValue() : 0) + iIntValue2, usage$n3 != null ? usage$n3.intValue() : 0, iIntValue2, usage$n3 != null);
    }

    private static final Integer parseUsage$n(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    private final JsonObject toolJson(ToolSpec t) {
        Object obj;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", t.getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", t.getDescription());
        try {
            JsonElement jsonElementSanitize = sanitize(this.json.parseToJsonElement(t.getParametersJsonSchema()));
            JsonObject jsonObject = jsonElementSanitize instanceof JsonObject ? (JsonObject) jsonElementSanitize : null;
            if (jsonObject != null && (obj = (JsonElement) jsonObject.get((Object) "properties")) != null && (obj instanceof JsonObject) && !((Map) obj).isEmpty()) {
                jsonObjectBuilder.put("parameters", jsonElementSanitize);
            }
            return jsonObjectBuilder.build();
        } catch (Exception e) {
            throw new IllegalArgumentException("工具 " + t.getName() + " 的参数 schema 不是合法 JSON", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$19$lambda$10$lambda$9(String str, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", str);
        putJsonArray.add(jsonObjectBuilder.build());
        return Unit.INSTANCE;
    }
}
