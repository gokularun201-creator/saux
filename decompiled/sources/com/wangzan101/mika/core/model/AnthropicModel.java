package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.usage.ModelHttpAttempts;
import com.wangzan101.mika.core.run.trace.TraceCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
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

/* JADX INFO: compiled from: AnthropicModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0010H\u0096@¢\u0006\u0002\u0010'JF\u0010(\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020+0*H\u0096@¢\u0006\u0002\u0010,J:\u0010-\u001a\u00020.2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00102\u001c\u0010/\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020.00\u0012\u0006\u0012\u0004\u0018\u0001010*H\u0082@¢\u0006\u0002\u00102J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0002J:\u00107\u001a\u0002082\u0006\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0006\u00109\u001a\u000204H\u0082@¢\u0006\u0002\u0010:J\"\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u00032\u0006\u0010?\u001a\u00020\u0003H\u0002J\u0018\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020&2\u0006\u0010B\u001a\u000204H\u0002J\u0016\u0010C\u001a\u00020D2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0010H\u0002J\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010F\u001a\u00020$H\u0002J\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010F\u001a\u00020$H\u0002J\u0010\u0010H\u001a\u00020!2\u0006\u0010I\u001a\u00020\u0003H\u0002J\u0014\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/core/model/AnthropicModel;", "Lcom/wangzan101/mika/core/model/StreamingChatModel;", "baseUrl", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "maxTokens", "", "headers", "", "reasoningEffort", "thinkingTypes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/Capabilities;Lokhttp3/OkHttpClient;Ljava/lang/Integer;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "name", "getName", "()Ljava/lang/String;", "endpoint", "thinkingType", "json", "Lkotlinx/serialization/json/Json;", "ephemeral", "Lkotlinx/serialization/json/JsonObject;", "staleThinking", "", "complete", "Lcom/wangzan101/mika/core/model/ModelReply;", "system", "messages", "Lcom/wangzan101/mika/core/model/Message;", "tools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dropStaleThinking", "Lcom/wangzan101/mika/core/model/RawResponse;", "send", "Lkotlin/coroutines/Continuation;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replays", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/model/Part$Thinking;", "request", "Lokhttp3/Request;", "stream", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapError", "Lcom/wangzan101/mika/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "retryAfter", "body", "toolJson", "t", "last", "buildMessages", "Lkotlinx/serialization/json/JsonArray;", "userBlocks", "m", "assistantBlocks", "parse", "text", "parseUsage", "Lcom/wangzan101/mika/core/model/Usage;", "el", "Lkotlinx/serialization/json/JsonElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnthropicModel implements StreamingChatModel {
    private final String apiKey;
    private final Capabilities capabilities;
    private final String endpoint;
    private final JsonObject ephemeral;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final int maxTokens;
    private final String model;
    private final String reasoningEffort;
    private final Set<String> staleThinking;
    private final String thinkingType;
    private final List<String> thinkingTypes;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.AnthropicModel$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.AnthropicModel", f = "AnthropicModel.kt", i = {}, l = {70}, m = "complete", n = {}, s = {})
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
            return AnthropicModel.this.complete(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.AnthropicModel$completeStreaming$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.AnthropicModel", f = "AnthropicModel.kt", i = {0, 0}, l = {SkinSpec.DEFAULT_SCRIM}, m = "completeStreaming", n = {"onText", "stream"}, s = {"L$0", "L$1"})
    static final class C13761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13761(Continuation<? super C13761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnthropicModel.this.completeStreaming(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.AnthropicModel$dropStaleThinking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.AnthropicModel", f = "AnthropicModel.kt", i = {0, 0}, l = {100, 102}, m = "dropStaleThinking", n = {"send", "sent"}, s = {"L$0", "L$1"})
    static final class C13781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13781(Continuation<? super C13781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnthropicModel.this.dropStaleThinking(null, null, this);
        }
    }

    public AnthropicModel(String baseUrl, String apiKey, String model, Capabilities capabilities, OkHttpClient http, Integer num, Map<String, String> headers, String str, List<String> list) {
        String str2;
        int iIntValue;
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
        this.reasoningEffort = str;
        this.thinkingTypes = list;
        this.endpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/v1/messages";
        if (str == null) {
            str2 = null;
        } else {
            str2 = Intrinsics.areEqual(str, ProviderStore.USE_NONE) ? UiStates.DISABLED : "adaptive";
        }
        if (str2 == null || (list != null && !list.contains(str2))) {
            str2 = null;
        }
        this.thinkingType = str2;
        if (num == null) {
            iIntValue = Intrinsics.areEqual(str2, "adaptive") ? 16000 : 4096;
        } else {
            iIntValue = num.intValue();
        }
        this.maxTokens = iIntValue;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.AnthropicModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnthropicModel.json$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "ephemeral");
        this.ephemeral = jsonObjectBuilder.build();
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        this.staleThinking = keySetViewNewKeySet;
    }

    public /* synthetic */ AnthropicModel(String str, String str2, String str3, Capabilities capabilities, OkHttpClient okHttpClient, Integer num, Map map, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "https://api.anthropic.com" : str, str2, str3, capabilities, okHttpClient, (i & 32) != 0 ? null : num, (i & 64) != 0 ? MapsKt.emptyMap() : map, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : list);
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
    public static final Unit json$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.AnthropicModel$complete$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/RawResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.AnthropicModel$complete$2", f = "AnthropicModel.kt", i = {}, l = {71, 71}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super RawResponse>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AnthropicModel.this.new AnonymousClass2(this.$system, this.$messages, this.$tools, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super RawResponse> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OkHttpClient okHttpClient;
            HttpSupport httpSupport;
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
            HttpSupport httpSupport2 = HttpSupport.INSTANCE;
            okHttpClient = AnthropicModel.this.http;
            this.L$0 = httpSupport2;
            this.L$1 = okHttpClient;
            this.label = 1;
            Object objRequest = AnthropicModel.this.request(this.$system, this.$messages, this.$tools, false, this);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            httpSupport = httpSupport2;
            obj = objRequest;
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
        Object objDropStaleThinking = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDropStaleThinking);
            Function1<? super Continuation<? super RawResponse>, ? extends Object> anonymousClass2 = new AnonymousClass2(str, list, list2, null);
            anonymousClass1.label = 1;
            objDropStaleThinking = dropStaleThinking(list, anonymousClass2, anonymousClass1);
            if (objDropStaleThinking == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDropStaleThinking);
        }
        RawResponse rawResponse = (RawResponse) objDropStaleThinking;
        int status = rawResponse.getStatus();
        String retryAfter = rawResponse.getRetryAfter();
        String body = rawResponse.getBody();
        if (200 > status || status >= 300) {
            throw mapError(status, retryAfter, body);
        }
        return parse(body);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.wangzan101.mika.core.model.StreamingChatModel
    public Object completeStreaming(String str, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) throws ModelError {
        C13761 c13761;
        Function1<? super String, Unit> function2;
        AnthropicStream anthropicStream;
        if (continuation instanceof C13761) {
            c13761 = (C13761) continuation;
            if ((c13761.label & Integer.MIN_VALUE) != 0) {
                c13761.label -= Integer.MIN_VALUE;
            } else {
                c13761 = new C13761(continuation);
            }
        } else {
            c13761 = new C13761(continuation);
        }
        C13761 c13762 = c13761;
        Object objDropStaleThinking = c13762.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13762.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDropStaleThinking);
            AnthropicStream anthropicStream2 = new AnthropicStream(this.endpoint, function1, new AnthropicModel$completeStreaming$stream$1(this));
            Function1<? super Continuation<? super RawResponse>, ? extends Object> c13772 = new C13772(str, list, list2, anthropicStream2, null);
            c13762.L$0 = function1;
            c13762.L$1 = anthropicStream2;
            c13762.label = 1;
            objDropStaleThinking = dropStaleThinking(list, c13772, c13762);
            if (objDropStaleThinking == coroutine_suspended) {
                return coroutine_suspended;
            }
            function2 = function1;
            anthropicStream = anthropicStream2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anthropicStream = (AnthropicStream) c13762.L$1;
            function2 = (Function1) c13762.L$0;
            ResultKt.throwOnFailure(objDropStaleThinking);
        }
        RawResponse rawResponse = (RawResponse) objDropStaleThinking;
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
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.AnthropicModel$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AnthropicModel.completeStreaming$lambda$4$lambda$3((Part.Text) obj2);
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
        return anthropicStream.finish();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.AnthropicModel$completeStreaming$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/RawResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.AnthropicModel$completeStreaming$2", f = "AnthropicModel.kt", i = {}, l = {83, 83}, m = "invokeSuspend", n = {}, s = {})
    static final class C13772 extends SuspendLambda implements Function1<Continuation<? super RawResponse>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ AnthropicStream $stream;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13772(String str, List<Message> list, List<ToolSpec> list2, AnthropicStream anthropicStream, Continuation<? super C13772> continuation) {
            super(1, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
            this.$stream = anthropicStream;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AnthropicModel.this.new C13772(this.$system, this.$messages, this.$tools, this.$stream, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super RawResponse> continuation) {
            return ((C13772) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.model.AnthropicModel$completeStreaming$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AnthropicModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
            AnonymousClass1(Object obj) {
                super(1, obj, AnthropicStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return Boolean.valueOf(((AnthropicStream) this.receiver).accept(p0));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ModelError.Proxy {
            OkHttpClient okHttpClient;
            HttpSupport httpSupport;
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
            HttpSupport httpSupport2 = HttpSupport.INSTANCE;
            okHttpClient = AnthropicModel.this.http;
            this.L$0 = httpSupport2;
            this.L$1 = okHttpClient;
            this.label = 1;
            Object objRequest = AnthropicModel.this.request(this.$system, this.$messages, this.$tools, true, this);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            httpSupport = httpSupport2;
            obj = objRequest;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            obj = httpSupport.stream(okHttpClient, (Request) obj, new AnonymousClass1(this.$stream), this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$4$lambda$3(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dropStaleThinking(List<Message> list, Function1<? super Continuation<? super RawResponse>, ? extends Object> function1, Continuation<? super RawResponse> continuation) {
        C13781 c13781;
        ArrayList arrayList;
        Object obj;
        Object obj2;
        if (continuation instanceof C13781) {
            c13781 = (C13781) continuation;
            if ((c13781.label & Integer.MIN_VALUE) != 0) {
                c13781.label -= Integer.MIN_VALUE;
            } else {
                c13781 = new C13781(continuation);
            }
        } else {
            c13781 = new C13781(continuation);
        }
        Object obj3 = c13781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13781.label;
        if (i != 0) {
            if (i == 1) {
                arrayList = (List) c13781.L$1;
                function1 = (Function1) c13781.L$0;
                ResultKt.throwOnFailure(obj3);
                obj = obj3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj3);
                obj2 = obj3;
            }
            return obj2;
        }
        ResultKt.throwOnFailure(obj3);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : list) {
            if (((Message) obj4).getRole() == Role.Assistant) {
                arrayList2.add(obj4);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList3, ((Message) it.next()).getParts());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : arrayList3) {
            if (obj5 instanceof Part.Thinking) {
                arrayList4.add(obj5);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj6 : arrayList4) {
            if (replays((Part.Thinking) obj6)) {
                arrayList5.add(obj6);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            String opaque = ((Part.Thinking) it2.next()).getOpaque();
            if (opaque != null) {
                arrayList6.add(opaque);
            }
        }
        arrayList = arrayList6;
        c13781.L$0 = function1;
        c13781.L$1 = arrayList;
        c13781.label = 1;
        Object objInvoke = function1.invoke(c13781);
        obj = objInvoke;
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        RawResponse rawResponse = (RawResponse) obj;
        int status = rawResponse.getStatus();
        obj2 = rawResponse;
        if (status == 400) {
            boolean zContains$default = StringsKt.contains$default((CharSequence) rawResponse.getBody(), (CharSequence) "bound to a different conversation", false, 2, (Object) null);
            obj2 = rawResponse;
            if (zContains$default) {
                obj2 = rawResponse;
                if (this.staleThinking.addAll(arrayList)) {
                    c13781.L$0 = null;
                    c13781.L$1 = null;
                    c13781.label = 2;
                    Object objInvoke2 = function1.invoke(c13781);
                    obj2 = objInvoke2;
                    if (objInvoke2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return obj2;
    }

    private final boolean replays(Part.Thinking p) {
        String opaque = p.getOpaque();
        return (opaque == null || Intrinsics.areEqual(this.thinkingType, UiStates.DISABLED) || this.staleThinking.contains(opaque) || SignedThinking.INSTANCE.block(p, this.endpoint) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object request(String str, List<Message> list, List<ToolSpec> list2, boolean z, Continuation<? super Request> continuation) {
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
            arrayList3.add(CollectionsKt.joinToString$default(arrayList4, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.AnthropicModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return AnthropicModel.request$lambda$11$lambda$10((Part.Text) obj3);
                }
            }, 30, null));
        }
        List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList3);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : listPlus) {
            if (((String) obj3).length() > 0) {
                arrayList5.add(obj3);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList5, "\n\n", null, null, 0, null, null, 62, null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, this.model);
        JsonElementBuildersKt.put(jsonObjectBuilder, "max_tokens", Boxing.boxInt(this.maxTokens));
        if (z) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "stream", Boxing.boxBoolean(true));
        }
        if (!StringsKt.isBlank(strJoinToString$default)) {
            JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "text");
            JsonElementBuildersKt.put(jsonObjectBuilder2, "text", strJoinToString$default);
            jsonObjectBuilder2.put("cache_control", this.ephemeral);
            jsonArrayBuilder.add(jsonObjectBuilder2.build());
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder.put("system", jsonArrayBuilder.build());
        }
        if (!list2.isEmpty()) {
            JsonArrayBuilder jsonArrayBuilder2 = new JsonArrayBuilder();
            int i = 0;
            for (Object obj4 : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                jsonArrayBuilder2.add(toolJson((ToolSpec) obj4, i == CollectionsKt.getLastIndex(list2)));
                i = i2;
            }
            Unit unit2 = Unit.INSTANCE;
            jsonObjectBuilder.put("tools", jsonArrayBuilder2.build());
        }
        jsonObjectBuilder.put("messages", buildMessages(list));
        String str2 = this.thinkingType;
        if (Intrinsics.areEqual(str2, UiStates.DISABLED)) {
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "thinking", new Function1() { // from class: com.wangzan101.mika.core.model.AnthropicModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return AnthropicModel.request$lambda$20$lambda$17((JsonObjectBuilder) obj5);
                }
            });
        } else if (Intrinsics.areEqual(str2, "adaptive")) {
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "thinking", new Function1() { // from class: com.wangzan101.mika.core.model.AnthropicModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return AnthropicModel.request$lambda$20$lambda$18((JsonObjectBuilder) obj5);
                }
            });
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "output_config", new Function1() { // from class: com.wangzan101.mika.core.model.AnthropicModel$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return AnthropicModel.request$lambda$20$lambda$19(this.f$0, (JsonObjectBuilder) obj5);
                }
            });
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Request.Builder builderHeader = ApiKeyTextKt.headerOrReject(ClientHeadersKt.withHeaders(new Request.Builder().url(this.endpoint), this.headers), "x-api-key", this.apiKey).header("anthropic-version", "2023-06-01");
        InferenceProtocol inferenceProtocol = InferenceProtocol.Anthropic;
        CoroutineContext context = continuation.getContext();
        if (context.get(TraceCall.INSTANCE) != null || context.get(ModelHttpAttempts.INSTANCE) != null) {
            builderHeader.tag(InferenceRequest.class, new InferenceRequest(inferenceProtocol, jsonObjectBuild, inferenceProtocol.getProvider()));
        }
        return builderHeader.post(RequestBody.INSTANCE.create(jsonObjectBuild.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence request$lambda$11$lambda$10(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$20$lambda$17(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", UiStates.DISABLED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$20$lambda$18(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "adaptive");
        JsonElementBuildersKt.put(putJsonObject, "display", "summarized");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$20$lambda$19(AnthropicModel anthropicModel, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "effort", anthropicModel.reasoningEffort);
        return Unit.INSTANCE;
    }

    private final ModelError mapError(int status, String retryAfter, String body) {
        ModelError badResponse;
        ModelError modelErrorOf = ModelAccessErrors.INSTANCE.of(status, body, this.model);
        if (modelErrorOf != null) {
            return modelErrorOf;
        }
        if (status == 401 || status == 403) {
            return new ModelError.Auth();
        }
        if (status != 402) {
            String str = body;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "credit balance is too low", false, 2, (Object) null)) {
                if (status == 429) {
                    return new ModelError.RateLimited(HttpSupport.retryAfterMs$default(HttpSupport.INSTANCE, retryAfter, null, 2, null));
                }
                if (status == 413 || StringsKt.contains$default((CharSequence) str, (CharSequence) "prompt is too long", false, 2, (Object) null) || ModelHttp.INSTANCE.contextTooLong(status, body)) {
                    return new ModelError.ContextTooLong();
                }
                if (status == 404) {
                    return new ModelError.ModelNotFound(this.model, ModelAccessErrors.INSTANCE.jsonDetail$core(body));
                }
                if (status == 529 || StringsKt.contains$default((CharSequence) str, (CharSequence) "overloaded_error", false, 2, (Object) null)) {
                    return new ModelError.Server(529, null, 2, null);
                }
                if (500 <= status && status < 600) {
                    return new ModelError.Server(status, null, 2, null);
                }
                if (status >= 400) {
                    badResponse = new ModelError.Server(status, ModelAccessErrors.INSTANCE.detail$core(body));
                } else {
                    badResponse = new ModelError.BadResponse("HTTP " + status + StringUtils.SPACE + StringsKt.take(body, 200), null, 2, null);
                }
                return badResponse;
            }
        }
        return new ModelError.QuotaExceeded();
    }

    private final JsonArray buildMessages(List<Message> messages) {
        ArrayList list;
        ArrayList arrayList = new ArrayList();
        int size = messages.size();
        if (messages.isEmpty()) {
            list = CollectionsKt.emptyList();
        } else {
            ListIterator<Message> listIterator = messages.listIterator(messages.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (!listIterator.previous().getUncached()) {
                        listIterator.next();
                        int size2 = messages.size() - listIterator.nextIndex();
                        if (size2 == 0) {
                            list = CollectionsKt.emptyList();
                            break;
                        }
                        ArrayList arrayList2 = new ArrayList(size2);
                        while (listIterator.hasNext()) {
                            arrayList2.add(listIterator.next());
                        }
                        list = arrayList2;
                        break;
                    }
                } else {
                    list = CollectionsKt.toList(messages);
                    break;
                }
            }
        }
        int size3 = size - list.size();
        int i = 0;
        Pair pair = null;
        for (Object obj : messages) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Message message = (Message) obj;
            if (message.getRole() != Role.System) {
                Object obj2 = message.getRole() == Role.Assistant ? "assistant" : "user";
                List<JsonObject> listAssistantBlocks = Intrinsics.areEqual(obj2, "assistant") ? assistantBlocks(message) : userBlocks(message);
                if (!listAssistantBlocks.isEmpty()) {
                    Pair pair2 = (Pair) CollectionsKt.lastOrNull((List) arrayList);
                    if (Intrinsics.areEqual(pair2 != null ? (String) pair2.getFirst() : null, obj2)) {
                        CollectionsKt.addAll((Collection) ((Pair) CollectionsKt.last((List) arrayList)).getSecond(), listAssistantBlocks);
                    } else {
                        arrayList.add(TuplesKt.to(obj2, CollectionsKt.toMutableList((Collection) listAssistantBlocks)));
                    }
                    if (Intrinsics.areEqual(obj2, "user") && i < size3) {
                        pair = TuplesKt.to(Integer.valueOf(CollectionsKt.getLastIndex(arrayList)), Integer.valueOf(CollectionsKt.getLastIndex((List) ((Pair) CollectionsKt.last((List) arrayList)).getSecond())));
                    }
                }
            }
            i = i2;
        }
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        int i3 = 0;
        for (Object obj3 : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair3 = (Pair) obj3;
            String str = (String) pair3.component1();
            ArrayList arrayList3 = (List) pair3.component2();
            if (pair != null) {
                Pair pair4 = ((Number) pair.getFirst()).intValue() == i3 ? pair : null;
                if (pair4 != null) {
                    int iIntValue = ((Number) pair4.component2()).intValue();
                    List list2 = arrayList3;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    int i5 = 0;
                    for (Object obj4 : list2) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        JsonObject jsonObject = (JsonObject) obj4;
                        if (i5 == iIntValue) {
                            jsonObject = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("cache_control", this.ephemeral)));
                        }
                        arrayList4.add(jsonObject);
                        i5 = i6;
                    }
                    arrayList3 = arrayList4;
                }
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, str);
            jsonObjectBuilder.put("content", new JsonArray(arrayList3));
            jsonArrayBuilder.add(jsonObjectBuilder.build());
            i3 = i4;
        }
        return jsonArrayBuilder.build();
    }

    private final List<JsonObject> userBlocks(Message m) {
        JsonObject jsonObjectBuild;
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (obj instanceof Part.ToolResult) {
                arrayList.add(obj);
            }
        }
        ArrayList<Part.ToolResult> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Part.ToolResult toolResult : arrayList2) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "tool_result");
            JsonElementBuildersKt.put(jsonObjectBuilder, "tool_use_id", toolResult.getCallId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "content", toolResult.getContent());
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_error", Boolean.valueOf(toolResult.isError()));
            arrayList3.add(jsonObjectBuilder.build());
        }
        ArrayList arrayList4 = arrayList3;
        List<Part> parts2 = m.getParts();
        ArrayList arrayList5 = new ArrayList();
        for (final Part part : parts2) {
            if (!(part instanceof Part.Text)) {
                boolean z = part instanceof Part.Image;
                if (z && getCapabilities().getVision()) {
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "image");
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder2, TaskService.EXTRA_SOURCE, new Function1() { // from class: com.wangzan101.mika.core.model.AnthropicModel$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AnthropicModel.userBlocks$lambda$36$lambda$34$lambda$33(part, (JsonObjectBuilder) obj2);
                        }
                    });
                    jsonObjectBuild = jsonObjectBuilder2.build();
                } else if (z) {
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "type", "text");
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "text", ResponsesModel.IMAGE_OMITTED);
                    jsonObjectBuild = jsonObjectBuilder3.build();
                } else {
                    jsonObjectBuild = null;
                }
            } else {
                JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder4, "type", "text");
                JsonElementBuildersKt.put(jsonObjectBuilder4, "text", ((Part.Text) part).getText());
                jsonObjectBuild = jsonObjectBuilder4.build();
            }
            if (jsonObjectBuild != null) {
                arrayList5.add(jsonObjectBuild);
            }
        }
        return CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userBlocks$lambda$36$lambda$34$lambda$33(Part part, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "base64");
        Part.Image image = (Part.Image) part;
        JsonElementBuildersKt.put(putJsonObject, "media_type", image.getMime());
        JsonElementBuildersKt.put(putJsonObject, McpCategory.DATA, image.getPngBase64());
        return Unit.INSTANCE;
    }

    private final List<JsonObject> assistantBlocks(Message m) {
        JsonObject jsonObject;
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList();
        for (Part part : parts) {
            JsonObject jsonObjectBuild = null;
            if (part instanceof Part.Thinking) {
                Part.Thinking thinking = (Part.Thinking) part;
                if (replays(thinking)) {
                    jsonObjectBuild = SignedThinking.INSTANCE.block(thinking, this.endpoint);
                }
            } else if (part instanceof Part.Text) {
                Part.Text text = (Part.Text) part;
                if (text.getText().length() != 0) {
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "type", "text");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "text", text.getText());
                    jsonObjectBuild = jsonObjectBuilder.build();
                }
            } else if (part instanceof Part.ToolCall) {
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "tool_use");
                Part.ToolCall toolCall = (Part.ToolCall) part;
                JsonElementBuildersKt.put(jsonObjectBuilder2, "id", toolCall.getId());
                JsonElementBuildersKt.put(jsonObjectBuilder2, "name", toolCall.getName());
                try {
                    jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(((Part.ToolCall) part).getArgsJson()));
                } catch (Exception unused) {
                    jsonObject = new JsonObject(MapsKt.emptyMap());
                }
                jsonObjectBuilder2.put("input", jsonObject);
                jsonObjectBuild = jsonObjectBuilder2.build();
            }
            if (jsonObjectBuild != null) {
                arrayList.add(jsonObjectBuild);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01e6 A[Catch: Exception -> 0x0204, ModelError -> 0x021b, TryCatch #2 {ModelError -> 0x021b, Exception -> 0x0204, blocks: (B:3:0x0008, B:5:0x001e, B:7:0x0024, B:8:0x0031, B:11:0x0039, B:13:0x004d, B:15:0x0053, B:18:0x005b, B:19:0x005f, B:21:0x0063, B:24:0x006a, B:26:0x0072, B:29:0x0078, B:33:0x0081, B:35:0x008b, B:38:0x0091, B:40:0x0097, B:44:0x00a2, B:48:0x00ae, B:50:0x00b3, B:52:0x00bd, B:53:0x00c7, B:56:0x00cf, B:58:0x00d7, B:60:0x00dd, B:62:0x00e3, B:67:0x00f0, B:68:0x00fd, B:71:0x0107, B:73:0x0111, B:76:0x0117, B:78:0x011d, B:83:0x012a, B:84:0x013f, B:87:0x0147, B:89:0x017c, B:90:0x0187, B:91:0x019b, B:93:0x01a5, B:96:0x01ab, B:99:0x01b3, B:100:0x01b7, B:102:0x01bb, B:108:0x01cd, B:118:0x01e8, B:105:0x01c4, B:109:0x01d0, B:112:0x01d9, B:113:0x01dc, B:116:0x01e3, B:117:0x01e6, B:120:0x01fa, B:121:0x0203), top: B:131:0x0008 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ModelReply parse(String text) throws ModelError {
        JsonArray jsonArray;
        StopReason stopReason;
        String contentOrNull;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        String contentOrNull2;
        String contentOrNull3;
        JsonPrimitive jsonPrimitive2;
        try {
            JsonObject jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(text));
            JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "content");
            if (jsonElement2 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement2)) == null) {
                throw new ModelError.BadResponse("缺少 content", null, 2, null);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonObject jsonObject2 = JsonElementKt.getJsonObject(it.next());
                JsonElement jsonElement3 = (JsonElement) jsonObject2.get((Object) "type");
                String contentOrNull4 = (jsonElement3 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive2);
                if (contentOrNull4 != null) {
                    switch (contentOrNull4.hashCode()) {
                        case -983248288:
                            if (contentOrNull4.equals("tool_use")) {
                                ArrayList arrayList2 = arrayList;
                                Object obj = jsonObject2.get((Object) "id");
                                Intrinsics.checkNotNull(obj);
                                String content = JsonElementKt.getJsonPrimitive((JsonElement) obj).getContent();
                                Object obj2 = jsonObject2.get((Object) "name");
                                Intrinsics.checkNotNull(obj2);
                                String content2 = JsonElementKt.getJsonPrimitive((JsonElement) obj2).getContent();
                                JsonObject jsonObject3 = (JsonElement) jsonObject2.get((Object) "input");
                                if (jsonObject3 == null) {
                                    jsonObject3 = new JsonObject(MapsKt.emptyMap());
                                }
                                arrayList2.add(new Part.ToolCall(content, content2, jsonObject3.toString(), (String) null, 8, (DefaultConstructorMarker) null));
                            }
                            break;
                        case -882361265:
                            if (contentOrNull4.equals("redacted_thinking")) {
                                Object obj3 = jsonObject2.get((Object) McpCategory.DATA);
                                JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                if (jsonPrimitive3 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null) {
                                    if (contentOrNull.length() <= 0) {
                                        contentOrNull = null;
                                    }
                                    if (contentOrNull != null) {
                                        arrayList.add(new Part.Thinking("", SignedThinking.INSTANCE.redacted(this.endpoint, contentOrNull)));
                                    }
                                }
                            }
                            break;
                        case 3556653:
                            if (contentOrNull4.equals("text") && (jsonElement = (JsonElement) jsonObject2.get((Object) "text")) != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                                if (contentOrNull2.length() <= 0) {
                                    contentOrNull2 = null;
                                }
                                if (contentOrNull2 != null) {
                                    arrayList.add(new Part.Text(contentOrNull2));
                                }
                            }
                            break;
                        case 1224578480:
                            if (contentOrNull4.equals("thinking")) {
                                Object obj4 = jsonObject2.get((Object) "thinking");
                                JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                String contentOrNull5 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                                if (contentOrNull5 == null) {
                                    contentOrNull5 = "";
                                }
                                Object obj5 = jsonObject2.get((Object) "signature");
                                JsonPrimitive jsonPrimitive5 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                                if (jsonPrimitive5 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null || contentOrNull3.length() <= 0) {
                                    contentOrNull3 = null;
                                }
                                if (contentOrNull5.length() > 0 || contentOrNull3 != null) {
                                    arrayList.add(new Part.Thinking(contentOrNull5, contentOrNull3 != null ? SignedThinking.INSTANCE.signed(this.endpoint, contentOrNull3) : null));
                                }
                            }
                            break;
                    }
                }
            }
            Object obj6 = jsonObject.get((Object) "stop_reason");
            JsonPrimitive jsonPrimitive6 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
            String contentOrNull6 = jsonPrimitive6 != null ? JsonElementKt.getContentOrNull(jsonPrimitive6) : null;
            if (contentOrNull6 != null) {
                switch (contentOrNull6.hashCode()) {
                    case -983248288:
                        if (!contentOrNull6.equals("tool_use")) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.ToolUse;
                        }
                        break;
                    case 1349567701:
                        if (!contentOrNull6.equals("max_tokens")) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.MaxTokens;
                        }
                        break;
                    case 1719370590:
                        if (!contentOrNull6.equals("stop_sequence")) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.EndTurn;
                        }
                        break;
                    case 1725563233:
                        if (!contentOrNull6.equals("end_turn")) {
                            stopReason = StopReason.Other;
                        } else {
                            stopReason = StopReason.EndTurn;
                        }
                        break;
                    default:
                        stopReason = StopReason.Other;
                        break;
                }
            } else {
                stopReason = StopReason.Other;
            }
            return new ModelReply(arrayList, stopReason, parseUsage((JsonElement) jsonObject.get((Object) "usage")));
        } catch (ModelError e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            throw new ModelError.BadResponse(StringsKt.take(message != null ? message : "", 200), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Usage parseUsage(JsonElement el) {
        Integer usage$n;
        JsonObject jsonObject = el instanceof JsonObject ? (JsonObject) el : null;
        if (jsonObject == null || (usage$n = parseUsage$n(jsonObject, "input_tokens")) == null) {
            return null;
        }
        int iIntValue = usage$n.intValue();
        Integer usage$n2 = parseUsage$n(jsonObject, "cache_read_input_tokens");
        int iIntValue2 = iIntValue + (usage$n2 != null ? usage$n2.intValue() : 0);
        Integer usage$n3 = parseUsage$n(jsonObject, "cache_creation_input_tokens");
        int iIntValue3 = (usage$n3 != null ? usage$n3.intValue() : 0) + iIntValue2;
        Integer usage$n4 = parseUsage$n(jsonObject, "output_tokens");
        return new Usage(iIntValue3, usage$n4 != null ? usage$n4.intValue() : 0, usage$n2 != null ? usage$n2.intValue() : 0, 0, usage$n2 != null, 8, null);
    }

    private static final Integer parseUsage$n(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    private final JsonObject toolJson(ToolSpec t, boolean last) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", t.getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", t.getDescription());
        try {
            jsonObjectBuilder.put("input_schema", this.json.parseToJsonElement(t.getParametersJsonSchema()));
            if (last) {
                jsonObjectBuilder.put("cache_control", this.ephemeral);
            }
            return jsonObjectBuilder.build();
        } catch (Exception e) {
            throw new IllegalArgumentException("工具 " + t.getName() + " 的参数 schema 不是合法 JSON", e);
        }
    }
}
