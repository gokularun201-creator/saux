package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.usage.ModelHttpAttempts;
import com.wangzan101.mika.core.run.trace.TraceCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 W2\u00020\u0001:\u0001WBÆ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000f\u0012Q\b\u0002\u0010\u0010\u001aK\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\n\u0010%\u001a\u0004\u0018\u00010\u0003H\u0002J2\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0*H\u0096@¢\u0006\u0002\u0010.JF\u0010/\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0*2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001901H\u0096@¢\u0006\u0002\u00102JP\u00103\u001a\u0002042\u0006\u0010(\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0*2\u0006\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u0002062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0082@¢\u0006\u0002\u00108J\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020:0*2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:0*H\u0002J\u0010\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020:H\u0002J\"\u0010>\u001a\u00020?2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010@\u001a\u0004\u0018\u00010\u00032\u0006\u0010A\u001a\u00020\u0003H\u0002J\u0010\u0010B\u001a\u00020:2\u0006\u0010C\u001a\u00020-H\u0002J\u001e\u0010D\u001a\b\u0012\u0004\u0012\u00020:0*2\u0006\u0010=\u001a\u00020+2\u0006\u0010E\u001a\u000206H\u0002J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020HH\u0002J\u0018\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00032\u0006\u0010L\u001a\u00020\"H\u0002J\u001e\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"\u0018\u00010N2\u0006\u0010=\u001a\u00020+H\u0002J\u0018\u0010O\u001a\u00020:2\u0006\u0010=\u001a\u00020+2\u0006\u0010E\u001a\u000206H\u0002J\u0010\u0010P\u001a\u0002062\u0006\u0010A\u001a\u00020\u0003H\u0002J\u0016\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00030*2\u0006\u0010A\u001a\u00020\u0003H\u0002J\u0010\u0010R\u001a\u00020'2\u0006\u0010K\u001a\u00020\u0003H\u0002J\u0014\u0010S\u001a\u0004\u0018\u00010T2\b\u0010U\u001a\u0004\u0018\u00010VH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000RW\u0010\u0010\u001aK\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/wangzan101/mika/core/model/OpenAiCompatModel;", "Lcom/wangzan101/mika/core/model/StreamingChatModel;", "baseUrl", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "reasoningField", "headers", "", "reasoningEffort", "keySupplier", "Lkotlin/Function0;", "onKeyRejected", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "key", "", "retryAfterMs", "", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/Capabilities;Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "getName", "()Ljava/lang/String;", "endpoint", "declaredVia", "Lcom/wangzan101/mika/core/model/ReasoningVia;", "json", "Lkotlinx/serialization/json/Json;", "resolveKey", "complete", "Lcom/wangzan101/mika/core/model/ModelReply;", "system", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "tools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "Lokhttp3/Request;", "stream", "", "includeUsage", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withCacheMarks", "Lkotlinx/serialization/json/JsonObject;", "wire", "marked", "m", "mapError", "Lcom/wangzan101/mika/core/model/ModelError;", "retryAfter", "body", "toolJson", "t", "serialize", "replayReasoning", "textOf", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/model/Part;", "thinking", "Lcom/wangzan101/mika/core/model/Part$Thinking;", "text", "via", "replayable", "Lkotlin/Pair;", "assistantJson", "looksLikeEvents", "eventsOf", "parse", "parseUsage", "Lcom/wangzan101/mika/core/model/Usage;", "el", "Lkotlinx/serialization/json/JsonElement;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenAiCompatModel implements StreamingChatModel {
    private static final JsonObject EPHEMERAL;

    @Deprecated
    public static final String STREAM_DONE = "[DONE]";
    private final String apiKey;
    private final Capabilities capabilities;
    private final ReasoningVia declaredVia;
    private final String endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final Function0<String> keySupplier;
    private final String model;
    private final Function3<String, Long, Integer, Unit> onKeyRejected;
    private final String reasoningEffort;
    private static final Companion Companion = new Companion(null);
    private static final Set<String> MARKABLE_ROLES = SetsKt.setOf((Object[]) new String[]{"system", "user", "tool"});

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiCompatModel$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiCompatModel", f = "OpenAiCompatModel.kt", i = {}, l = {63}, m = "complete", n = {}, s = {})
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
            return OpenAiCompatModel.this.complete(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiCompatModel$completeStreaming$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiCompatModel", f = "OpenAiCompatModel.kt", i = {0, 0, 0, 0, 0, 1}, l = {79, SkinSpec.MAX_SCRIM}, m = "completeStreaming", n = {"system", "messages", "tools", "onText", "stream", "onText"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
    static final class C13881 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C13881(Continuation<? super C13881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenAiCompatModel.this.completeStreaming(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OpenAiCompatModel(String baseUrl, String str, String model, Capabilities capabilities, OkHttpClient http, String str2, Map<String, String> headers, String str3, Function0<String> function0, Function3<? super String, ? super Long, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.apiKey = str;
        this.model = model;
        this.capabilities = capabilities;
        this.http = http;
        this.headers = headers;
        this.reasoningEffort = str3;
        this.keySupplier = function0;
        this.onKeyRejected = function3;
        this.endpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/chat/completions";
        this.declaredVia = ReasoningVia.INSTANCE.ofField(str2);
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    public Capabilities getCapabilities() {
        return this.capabilities;
    }

    public /* synthetic */ OpenAiCompatModel(String str, String str2, String str3, Capabilities capabilities, OkHttpClient okHttpClient, String str4, Map map, String str5, Function0 function0, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, capabilities, okHttpClient, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? MapsKt.emptyMap() : map, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : function0, (i & 512) != 0 ? null : function3);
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

    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/model/OpenAiCompatModel$Companion;", "", "<init>", "()V", "MARKABLE_ROLES", "", "", "getMARKABLE_ROLES", "()Ljava/util/Set;", "EPHEMERAL", "Lkotlinx/serialization/json/JsonObject;", "getEPHEMERAL", "()Lkotlinx/serialization/json/JsonObject;", "STREAM_DONE", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getMARKABLE_ROLES() {
            return OpenAiCompatModel.MARKABLE_ROLES;
        }

        public final JsonObject getEPHEMERAL() {
            return OpenAiCompatModel.EPHEMERAL;
        }
    }

    static {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "ephemeral");
        EPHEMERAL = jsonObjectBuilder.build();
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
            OpenAiCompatModel$complete$response$1 openAiCompatModel$complete$response$1 = new OpenAiCompatModel$complete$response$1(this);
            Function3<String, Long, Integer, Unit> function3 = this.onKeyRejected;
            OpenAiCompatModel$complete$response$2 openAiCompatModel$complete$response$2 = new OpenAiCompatModel$complete$response$2(this, str, list, list2, null);
            anonymousClass1.label = 1;
            objRequestWithKeyRotation = KeyRotationKt.requestWithKeyRotation(openAiCompatModel$complete$response$1, function3, openAiCompatModel$complete$response$2, anonymousClass1);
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
        if (!looksLikeEvents(body)) {
            return parse(body);
        }
        OpenAiStream openAiStream = new OpenAiStream(new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.complete$lambda$2((String) obj);
            }
        }, new OpenAiCompatModel$complete$stream$2(this), new OpenAiCompatModel$complete$stream$3(this));
        rawResponse.replay(eventsOf(body), new AnonymousClass2(openAiStream));
        return openAiStream.finish();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiCompatModel$complete$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function1<String, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, OpenAiStream.class, "accept", "accept(Ljava/lang/String;)Z", 8);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) throws ModelError {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0) throws ModelError {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((OpenAiStream) this.receiver).accept(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit complete$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0181  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.wangzan101.mika.core.model.OpenAiStream] */
    @Override // com.wangzan101.mika.core.model.StreamingChatModel
    public Object completeStreaming(String str, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) throws ModelError {
        C13881 c13881;
        Ref.ObjectRef objectRef;
        String str2;
        List<Message> list3;
        List<ToolSpec> list4;
        String str3;
        Object objComplete;
        ArrayList arrayList;
        String strJoinToString$default;
        String str4;
        Function1<? super String, Unit> function2 = function1;
        if (continuation instanceof C13881) {
            c13881 = (C13881) continuation;
            if ((c13881.label & Integer.MIN_VALUE) != 0) {
                c13881.label -= Integer.MIN_VALUE;
            } else {
                c13881 = new C13881(continuation);
            }
        } else {
            c13881 = new C13881(continuation);
        }
        C13881 c13882 = c13881;
        Object objRequestWithKeyRotation = c13882.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13882.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRequestWithKeyRotation);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = new OpenAiStream(function2, new OpenAiCompatModel$completeStreaming$stream$1(this), new OpenAiCompatModel$completeStreaming$stream$2(this));
            OpenAiCompatModel$completeStreaming$response$1 openAiCompatModel$completeStreaming$response$1 = new OpenAiCompatModel$completeStreaming$response$1(this);
            Function3<String, Long, Integer, Unit> function3 = this.onKeyRejected;
            objectRef = objectRef2;
            OpenAiCompatModel$completeStreaming$response$2 openAiCompatModel$completeStreaming$response$2 = new OpenAiCompatModel$completeStreaming$response$2(objectRef2, function1, this, str, list, list2, null);
            str2 = str;
            c13882.L$0 = str2;
            list3 = list;
            c13882.L$1 = list3;
            list4 = list2;
            c13882.L$2 = list4;
            c13882.L$3 = function2;
            c13882.L$4 = objectRef;
            c13882.label = 1;
            objRequestWithKeyRotation = KeyRotationKt.requestWithKeyRotation(openAiCompatModel$completeStreaming$response$1, function3, openAiCompatModel$completeStreaming$response$2, c13882);
            if (objRequestWithKeyRotation == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) c13882.L$4;
                Function1<? super String, Unit> function4 = (Function1) c13882.L$3;
                list4 = (List) c13882.L$2;
                List<Message> list5 = (List) c13882.L$1;
                String str5 = (String) c13882.L$0;
                ResultKt.throwOnFailure(objRequestWithKeyRotation);
                objectRef = objectRef3;
                function2 = function4;
                list3 = list5;
                str2 = str5;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Function1<? super String, Unit> function5 = (Function1) c13882.L$0;
                ResultKt.throwOnFailure(objRequestWithKeyRotation);
                function2 = function5;
                objComplete = objRequestWithKeyRotation;
                str3 = null;
            }
            List<Part> parts = ((ModelReply) objComplete).getParts();
            arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OpenAiCompatModel.completeStreaming$lambda$4$lambda$3((Part.Text) obj2);
                }
            }, 30, null);
            if (strJoinToString$default.length() > 0) {
                str4 = strJoinToString$default;
            } else {
                str4 = str3;
            }
            if (str4 != null) {
                function2.invoke(str4);
            }
            return objComplete;
        }
        RawResponse rawResponse = (RawResponse) objRequestWithKeyRotation;
        int status = rawResponse.getStatus();
        String retryAfter = rawResponse.getRetryAfter();
        String body = rawResponse.getBody();
        if (200 > status || status >= 300) {
            if (status == 400 && StringsKt.contains((CharSequence) body, (CharSequence) "stream", true)) {
                c13882.L$0 = function2;
                str3 = null;
                c13882.L$1 = null;
                c13882.L$2 = null;
                c13882.L$3 = null;
                c13882.L$4 = null;
                c13882.label = 2;
                objComplete = complete(str2, list3, list4, c13882);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List<Part> parts2 = ((ModelReply) objComplete).getParts();
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (obj instanceof Part.Text) {
                        arrayList.add(obj);
                    }
                }
                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenAiCompatModel.completeStreaming$lambda$4$lambda$3((Part.Text) obj2);
                    }
                }, 30, null);
                if (strJoinToString$default.length() > 0) {
                    str4 = strJoinToString$default;
                } else {
                    str4 = str3;
                }
                if (str4 != null) {
                    function2.invoke(str4);
                }
                return objComplete;
            }
            throw mapError(status, retryAfter, body);
        }
        if (body.length() > 0) {
            ModelReply modelReply = parse(body);
            List<Part> parts3 = modelReply.getParts();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : parts3) {
                if (obj2 instanceof Part.Text) {
                    arrayList2.add(obj2);
                }
            }
            String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return OpenAiCompatModel.completeStreaming$lambda$7$lambda$5((Part.Text) obj3);
                }
            }, 30, null);
            String str6 = strJoinToString$default2.length() > 0 ? strJoinToString$default2 : null;
            if (str6 != null) {
                function2.invoke(str6);
            }
            return modelReply;
        }
        return ((OpenAiStream) objectRef.element).finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$4$lambda$3(Part.Text part) {
        Intrinsics.checkNotNullParameter(part, "part");
        return part.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$7$lambda$5(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$16$lambda$14(List list, OpenAiCompatModel openAiCompatModel, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            putJsonArray.add(openAiCompatModel.toolJson((ToolSpec) it.next()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$16$lambda$15(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "include_usage", (Boolean) true);
        return Unit.INSTANCE;
    }

    private final JsonObject marked(JsonObject m) {
        ArrayList arrayListListOf;
        Object obj = (JsonElement) m.get("content");
        if (!(obj instanceof JsonPrimitive)) {
            if (!(obj instanceof JsonArray)) {
                return m;
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.getJsonObject((JsonElement) it.next()));
            }
            arrayListListOf = arrayList;
        } else {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "text");
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", ((JsonPrimitive) obj).getContent());
            arrayListListOf = CollectionsKt.listOf(jsonObjectBuilder.build());
        }
        return arrayListListOf.isEmpty() ? m : new JsonObject(MapsKt.plus(m, TuplesKt.to("content", new JsonArray(CollectionsKt.plus((Collection<? extends JsonObject>) CollectionsKt.dropLast(arrayListListOf, 1), new JsonObject(MapsKt.plus((Map) CollectionsKt.last(arrayListListOf), TuplesKt.to("cache_control", EPHEMERAL))))))));
    }

    private final ModelError mapError(int status, String retryAfter, String body) {
        return ModelHttp.INSTANCE.openAiError(status, retryAfter, body, this.model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolJson$lambda$23$lambda$22(ToolSpec toolSpec, OpenAiCompatModel openAiCompatModel, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "name", toolSpec.getName());
        JsonElementBuildersKt.put(putJsonObject, "description", toolSpec.getDescription());
        try {
            putJsonObject.put("parameters", openAiCompatModel.json.parseToJsonElement(toolSpec.getParametersJsonSchema()));
            return Unit.INSTANCE;
        } catch (Exception e) {
            throw new IllegalArgumentException("工具 " + toolSpec.getName() + " 的参数 schema 不是合法 JSON", e);
        }
    }

    private final List<JsonObject> serialize(Message m, boolean replayReasoning) {
        boolean z;
        JsonObjectBuilder jsonObjectBuilder;
        if (m.getRole() == Role.Assistant) {
            return CollectionsKt.listOf(assistantJson(m, replayReasoning));
        }
        ArrayList arrayList = new ArrayList();
        List<Part> parts = m.getParts();
        ArrayList<Part.ToolResult> arrayList2 = new ArrayList();
        for (Object obj : parts) {
            if (obj instanceof Part.ToolResult) {
                arrayList2.add(obj);
            }
        }
        for (Part.ToolResult toolResult : arrayList2) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, InterfacesKt.DESCRIBED_ROLE, "tool");
            JsonElementBuildersKt.put(jsonObjectBuilder2, "tool_call_id", toolResult.getCallId());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "content", toolResult.getContent());
            arrayList.add(jsonObjectBuilder2.build());
        }
        List<Part> parts2 = m.getParts();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : parts2) {
            Part part = (Part) obj2;
            if ((part instanceof Part.Text) || (part instanceof Part.Image)) {
                arrayList3.add(obj2);
            }
        }
        final ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty()) {
            String str = m.getRole() == Role.System ? "system" : "user";
            ArrayList arrayList5 = arrayList4;
            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                Iterator it = arrayList5.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Part) it.next()) instanceof Part.Image) {
                            if (getCapabilities().getVision()) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    break;
                }
            }
            z = false;
            break;
            ArrayList arrayList6 = arrayList;
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, InterfacesKt.DESCRIBED_ROLE, str);
            if (!z) {
                jsonObjectBuilder = jsonObjectBuilder3;
                JsonElementBuildersKt.put(jsonObjectBuilder, "content", CollectionsKt.joinToString$default(arrayList5, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return OpenAiCompatModel.serialize$lambda$33$lambda$28(this.f$0, (Part) obj3);
                    }
                }, 30, null));
            } else {
                jsonObjectBuilder = jsonObjectBuilder3;
                JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "content", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return OpenAiCompatModel.serialize$lambda$33$lambda$32(arrayList4, this, (JsonArrayBuilder) obj3);
                    }
                });
            }
            arrayList6.add(jsonObjectBuilder.build());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence serialize$lambda$33$lambda$28(OpenAiCompatModel openAiCompatModel, Part it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return openAiCompatModel.textOf(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$33$lambda$32(List list, OpenAiCompatModel openAiCompatModel, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Part part = (Part) it.next();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            if (part instanceof Part.Image) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "type", "image_url");
                JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "image_url", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.serialize$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(part, (JsonObjectBuilder) obj);
                    }
                });
            } else {
                JsonElementBuildersKt.put(jsonObjectBuilder, "type", "text");
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", openAiCompatModel.textOf(part));
            }
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(Part part, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        Part.Image image = (Part.Image) part;
        JsonElementBuildersKt.put(putJsonObject, ImagesContract.URL, "data:" + image.getMime() + ";base64," + image.getPngBase64());
        return Unit.INSTANCE;
    }

    private final String textOf(Part p) {
        if (p instanceof Part.Text) {
            return ((Part.Text) p).getText();
        }
        return p instanceof Part.Image ? ResponsesModel.IMAGE_OMITTED : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Part.Thinking thinking(String text, ReasoningVia via) {
        return new Part.Thinking(text, via.tag(this.endpoint));
    }

    private final Pair<String, ReasoningVia> replayable(Message m) {
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (obj instanceof Part.Thinking) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Part.Thinking thinking = (Part.Thinking) it.next();
            ReasoningVia reasoningViaOf = ReasoningVia.INSTANCE.of(thinking.getOpaque(), this.endpoint);
            Pair pair = reasoningViaOf != null ? TuplesKt.to(thinking.getText(), reasoningViaOf) : null;
            if (pair != null) {
                arrayList3.add(pair);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty()) {
            return TuplesKt.to(CollectionsKt.joinToString$default(arrayList4, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OpenAiCompatModel.replayable$lambda$36((Pair) obj2);
                }
            }, 30, null), ((Pair) CollectionsKt.first((List) arrayList4)).getSecond());
        }
        ReasoningVia reasoningVia = this.declaredVia;
        if (reasoningVia == null) {
            return null;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((Part.Thinking) obj2).getOpaque() == null) {
                arrayList5.add(obj2);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList5, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return OpenAiCompatModel.replayable$lambda$38((Part.Thinking) obj3);
            }
        }, 30, null);
        if (strJoinToString$default.length() == 0) {
            return null;
        }
        return TuplesKt.to(strJoinToString$default, reasoningVia);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replayable$lambda$36(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (CharSequence) it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replayable$lambda$38(Part.Thinking it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final JsonObject assistantJson(Message m, boolean replayReasoning) {
        ReasoningVia second;
        String field;
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (obj instanceof Part.Text) {
                arrayList.add(obj);
            }
        }
        final String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return OpenAiCompatModel.assistantJson$lambda$39((Part.Text) obj2);
            }
        }, 30, null);
        List<Part> parts2 = m.getParts();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : parts2) {
            if (obj2 instanceof Part.ToolCall) {
                arrayList2.add(obj2);
            }
        }
        final ArrayList arrayList3 = arrayList2;
        final Pair<String, ReasoningVia> pairReplayable = replayReasoning ? replayable(m) : null;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, "assistant");
        if ((pairReplayable != null ? pairReplayable.getSecond() : null) == ReasoningVia.ThinkingChunks) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "content", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return OpenAiCompatModel.assistantJson$lambda$50$lambda$44(strJoinToString$default, pairReplayable, (JsonArrayBuilder) obj3);
                }
            });
        } else if (strJoinToString$default.length() != 0 || arrayList3.isEmpty()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "content", strJoinToString$default);
        } else {
            jsonObjectBuilder.put("content", JsonNull.INSTANCE);
        }
        if (pairReplayable != null && (second = pairReplayable.getSecond()) != null && (field = second.getField()) != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, field, pairReplayable.getFirst());
        }
        if (!arrayList3.isEmpty()) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "tool_calls", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return OpenAiCompatModel.assistantJson$lambda$50$lambda$49(arrayList3, (JsonArrayBuilder) obj3);
                }
            });
        }
        return jsonObjectBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assistantJson$lambda$39(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$50$lambda$44(final String str, final Pair pair, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.assistantJson$lambda$50$lambda$44$lambda$42(pair, (JsonObjectBuilder) obj);
            }
        });
        if (str.length() > 0) {
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.assistantJson$lambda$50$lambda$44$lambda$43(str, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$50$lambda$44$lambda$42(final Pair pair, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "type", "thinking");
        JsonElementBuildersKt.putJsonArray(addJsonObject, "thinking", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.assistantJson$lambda$50$lambda$44$lambda$42$lambda$41(pair, (JsonArrayBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$50$lambda$44$lambda$42$lambda$41(final Pair pair, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.assistantJson$lambda$50$lambda$44$lambda$42$lambda$41$lambda$40(pair, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$50$lambda$44$lambda$42$lambda$41$lambda$40(Pair pair, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "type", "text");
        JsonElementBuildersKt.put(addJsonObject, "text", (String) pair.getFirst());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$50$lambda$44$lambda$43(String str, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "type", "text");
        JsonElementBuildersKt.put(addJsonObject, "text", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$50$lambda$49(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Part.ToolCall toolCall = (Part.ToolCall) it.next();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", toolCall.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "function");
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "function", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.assistantJson$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46(toolCall, (JsonObjectBuilder) obj);
                }
            });
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46(Part.ToolCall toolCall, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "name", toolCall.getName());
        JsonElementBuildersKt.put(putJsonObject, "arguments", toolCall.getArgsJson());
        return Unit.INSTANCE;
    }

    private final boolean looksLikeEvents(String body) {
        String string = StringsKt.trimStart((CharSequence) body).toString();
        return StringsKt.startsWith$default(string, "data:", false, 2, (Object) null) || StringsKt.startsWith$default(string, "event:", false, 2, (Object) null);
    }

    private final List<String> eventsOf(String body) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : StringsKt.lineSequence(body)) {
            if (str.length() == 0) {
                eventsOf$dispatch(arrayList2, arrayList);
            } else if (StringsKt.startsWith$default(str, "data:", false, 2, (Object) null)) {
                arrayList2.add(StringsKt.removePrefix(StringsKt.removePrefix(str, (CharSequence) "data:"), (CharSequence) StringUtils.SPACE));
            }
        }
        eventsOf$dispatch(arrayList2, arrayList);
        if (!Intrinsics.areEqual(CollectionsKt.lastOrNull((List) arrayList), STREAM_DONE)) {
            arrayList.add(STREAM_DONE);
        }
        return arrayList;
    }

    private static final void eventsOf$dispatch(List<String> list, List<String> list2) {
        if (list.isEmpty()) {
            return;
        }
        list2.add(CollectionsKt.joinToString$default(list, StringUtils.LF, null, null, 0, null, null, 62, null));
        list.clear();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0202 A[Catch: Exception -> 0x024d, ModelError -> 0x0264, TryCatch #2 {ModelError -> 0x0264, Exception -> 0x024d, blocks: (B:3:0x0004, B:5:0x001c, B:7:0x0022, B:9:0x002c, B:11:0x0032, B:13:0x003c, B:15:0x0042, B:16:0x0055, B:18:0x005b, B:20:0x0070, B:23:0x0076, B:25:0x007c, B:30:0x0089, B:36:0x0095, B:37:0x00ab, B:39:0x00b7, B:41:0x00cb, B:43:0x00d1, B:44:0x00e1, B:46:0x00ed, B:57:0x0121, B:59:0x0129, B:62:0x012f, B:63:0x0135, B:65:0x013b, B:67:0x0187, B:69:0x018d, B:71:0x0193, B:77:0x01a2, B:78:0x01b2, B:80:0x01bc, B:83:0x01c2, B:85:0x01c8, B:86:0x01cc, B:88:0x01d0, B:98:0x01ec, B:115:0x0225, B:91:0x01d9, B:94:0x01e2, B:95:0x01e5, B:99:0x01ef, B:102:0x01f8, B:103:0x01fb, B:105:0x0202, B:114:0x0223, B:108:0x020c, B:109:0x0210, B:111:0x0216, B:113:0x0220, B:47:0x00fd, B:49:0x0101, B:51:0x0109, B:56:0x0116, B:117:0x023d, B:118:0x0244, B:119:0x0245, B:120:0x024c), top: B:129:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x020c A[Catch: Exception -> 0x024d, ModelError -> 0x0264, TryCatch #2 {ModelError -> 0x0264, Exception -> 0x024d, blocks: (B:3:0x0004, B:5:0x001c, B:7:0x0022, B:9:0x002c, B:11:0x0032, B:13:0x003c, B:15:0x0042, B:16:0x0055, B:18:0x005b, B:20:0x0070, B:23:0x0076, B:25:0x007c, B:30:0x0089, B:36:0x0095, B:37:0x00ab, B:39:0x00b7, B:41:0x00cb, B:43:0x00d1, B:44:0x00e1, B:46:0x00ed, B:57:0x0121, B:59:0x0129, B:62:0x012f, B:63:0x0135, B:65:0x013b, B:67:0x0187, B:69:0x018d, B:71:0x0193, B:77:0x01a2, B:78:0x01b2, B:80:0x01bc, B:83:0x01c2, B:85:0x01c8, B:86:0x01cc, B:88:0x01d0, B:98:0x01ec, B:115:0x0225, B:91:0x01d9, B:94:0x01e2, B:95:0x01e5, B:99:0x01ef, B:102:0x01f8, B:103:0x01fb, B:105:0x0202, B:114:0x0223, B:108:0x020c, B:109:0x0210, B:111:0x0216, B:113:0x0220, B:47:0x00fd, B:49:0x0101, B:51:0x0109, B:56:0x0116, B:117:0x023d, B:118:0x0244, B:119:0x0245, B:120:0x024c), top: B:129:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0216 A[Catch: Exception -> 0x024d, ModelError -> 0x0264, TryCatch #2 {ModelError -> 0x0264, Exception -> 0x024d, blocks: (B:3:0x0004, B:5:0x001c, B:7:0x0022, B:9:0x002c, B:11:0x0032, B:13:0x003c, B:15:0x0042, B:16:0x0055, B:18:0x005b, B:20:0x0070, B:23:0x0076, B:25:0x007c, B:30:0x0089, B:36:0x0095, B:37:0x00ab, B:39:0x00b7, B:41:0x00cb, B:43:0x00d1, B:44:0x00e1, B:46:0x00ed, B:57:0x0121, B:59:0x0129, B:62:0x012f, B:63:0x0135, B:65:0x013b, B:67:0x0187, B:69:0x018d, B:71:0x0193, B:77:0x01a2, B:78:0x01b2, B:80:0x01bc, B:83:0x01c2, B:85:0x01c8, B:86:0x01cc, B:88:0x01d0, B:98:0x01ec, B:115:0x0225, B:91:0x01d9, B:94:0x01e2, B:95:0x01e5, B:99:0x01ef, B:102:0x01f8, B:103:0x01fb, B:105:0x0202, B:114:0x0223, B:108:0x020c, B:109:0x0210, B:111:0x0216, B:113:0x0220, B:47:0x00fd, B:49:0x0101, B:51:0x0109, B:56:0x0116, B:117:0x023d, B:118:0x0244, B:119:0x0245, B:120:0x024c), top: B:129:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[LOOP:2: B:109:0x0210->B:140:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ec A[Catch: Exception -> 0x024d, ModelError -> 0x0264, TryCatch #2 {ModelError -> 0x0264, Exception -> 0x024d, blocks: (B:3:0x0004, B:5:0x001c, B:7:0x0022, B:9:0x002c, B:11:0x0032, B:13:0x003c, B:15:0x0042, B:16:0x0055, B:18:0x005b, B:20:0x0070, B:23:0x0076, B:25:0x007c, B:30:0x0089, B:36:0x0095, B:37:0x00ab, B:39:0x00b7, B:41:0x00cb, B:43:0x00d1, B:44:0x00e1, B:46:0x00ed, B:57:0x0121, B:59:0x0129, B:62:0x012f, B:63:0x0135, B:65:0x013b, B:67:0x0187, B:69:0x018d, B:71:0x0193, B:77:0x01a2, B:78:0x01b2, B:80:0x01bc, B:83:0x01c2, B:85:0x01c8, B:86:0x01cc, B:88:0x01d0, B:98:0x01ec, B:115:0x0225, B:91:0x01d9, B:94:0x01e2, B:95:0x01e5, B:99:0x01ef, B:102:0x01f8, B:103:0x01fb, B:105:0x0202, B:114:0x0223, B:108:0x020c, B:109:0x0210, B:111:0x0216, B:113:0x0220, B:47:0x00fd, B:49:0x0101, B:51:0x0109, B:56:0x0116, B:117:0x023d, B:118:0x0244, B:119:0x0245, B:120:0x024c), top: B:129:0x0004 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ModelReply parse(String text) throws ModelError {
        JsonArray jsonArray;
        JsonElement jsonElement;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        Pair pair;
        String contentOrNull;
        ArrayList arrayList;
        Iterator it;
        StopReason stopReason;
        String contentOrNull2;
        JsonPrimitive jsonPrimitive;
        String contentOrNull3;
        try {
            JsonObject jsonObject3 = JsonElementKt.getJsonObject(this.json.parseToJsonElement(text));
            JsonElement jsonElement2 = (JsonElement) jsonObject3.get((Object) "choices");
            if (jsonElement2 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement2)) == null || (jsonElement = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray)) == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement)) == null) {
                throw new ModelError.BadResponse("缺少 choices", null, 2, null);
            }
            JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "message");
            if (jsonElement3 == null || (jsonObject2 = JsonElementKt.getJsonObject(jsonElement3)) == null) {
                throw new ModelError.BadResponse("缺少 message", null, 2, null);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = ReasoningVia.INSTANCE.getFields().iterator();
            do {
                if (!it2.hasNext()) {
                    pair = null;
                    break;
                }
                ReasoningVia reasoningVia = (ReasoningVia) it2.next();
                String field = reasoningVia.getField();
                Intrinsics.checkNotNull(field);
                Object obj = jsonObject2.get((Object) field);
                JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive2 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                    pair = null;
                } else {
                    if (contentOrNull3.length() <= 0) {
                        contentOrNull3 = null;
                    }
                    if (contentOrNull3 != null) {
                        pair = TuplesKt.to(contentOrNull3, reasoningVia);
                    } else {
                        pair = null;
                    }
                }
            } while (pair == null);
            if (pair != null) {
                arrayList2.add(thinking((String) pair.component1(), (ReasoningVia) pair.component2()));
            }
            JsonElement jsonElement4 = (JsonElement) jsonObject2.get((Object) "content");
            if (jsonElement4 instanceof JsonArray) {
                ContentChunks contentChunksOf = ContentChunks.INSTANCE.of((JsonArray) jsonElement4);
                if (contentChunksOf.getThinking().length() > 0 && arrayList2.isEmpty()) {
                    arrayList2.add(thinking(contentChunksOf.getThinking(), ReasoningVia.ThinkingChunks));
                }
                if (contentChunksOf.getText().length() > 0) {
                    arrayList2.add(new Part.Text(contentChunksOf.getText()));
                }
            } else if ((jsonElement4 instanceof JsonPrimitive) && (contentOrNull = JsonElementKt.getContentOrNull((JsonPrimitive) jsonElement4)) != null) {
                if (contentOrNull.length() <= 0) {
                    contentOrNull = null;
                }
                if (contentOrNull != null) {
                    arrayList2.add(new Part.Text(contentOrNull));
                }
            }
            Object obj2 = jsonObject2.get((Object) "tool_calls");
            JsonArray jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArray2 != null) {
                Iterator<JsonElement> it3 = jsonArray2.iterator();
                while (it3.hasNext()) {
                    JsonObject jsonObject4 = JsonElementKt.getJsonObject(it3.next());
                    Object obj3 = jsonObject4.get((Object) "function");
                    Intrinsics.checkNotNull(obj3);
                    JsonObject jsonObject5 = JsonElementKt.getJsonObject((JsonElement) obj3);
                    ArrayList arrayList3 = arrayList2;
                    Object obj4 = jsonObject4.get((Object) "id");
                    Intrinsics.checkNotNull(obj4);
                    String content = JsonElementKt.getJsonPrimitive((JsonElement) obj4).getContent();
                    Object obj5 = jsonObject5.get((Object) "name");
                    Intrinsics.checkNotNull(obj5);
                    String content2 = JsonElementKt.getJsonPrimitive((JsonElement) obj5).getContent();
                    JsonElement jsonElement5 = (JsonElement) jsonObject5.get((Object) "arguments");
                    if (jsonElement5 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                        contentOrNull2 = "{}";
                    } else {
                        if (StringsKt.isBlank(contentOrNull2)) {
                            contentOrNull2 = null;
                        }
                        if (contentOrNull2 == null) {
                            contentOrNull2 = "{}";
                        }
                    }
                    arrayList3.add(new Part.ToolCall(content, content2, contentOrNull2, (String) null, 8, (DefaultConstructorMarker) null));
                }
            }
            Object obj6 = jsonObject.get((Object) "finish_reason");
            JsonPrimitive jsonPrimitive3 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
            String contentOrNull4 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
            if (contentOrNull4 != null) {
                switch (contentOrNull4.hashCode()) {
                    case -1106363674:
                        if (contentOrNull4.equals("length")) {
                            stopReason = StopReason.MaxTokens;
                        } else {
                            arrayList = arrayList2;
                            if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (((Part) it.next()) instanceof Part.ToolCall) {
                                        stopReason = StopReason.ToolUse;
                                        break;
                                    }
                                }
                            }
                            stopReason = StopReason.Other;
                        }
                        break;
                    case -25949074:
                        if (contentOrNull4.equals("tool_calls")) {
                            stopReason = StopReason.ToolUse;
                        } else {
                            arrayList = arrayList2;
                            if (arrayList instanceof Collection) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (((Part) it.next()) instanceof Part.ToolCall) {
                                        stopReason = StopReason.ToolUse;
                                        break;
                                    }
                                }
                                stopReason = StopReason.Other;
                            } else {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (((Part) it.next()) instanceof Part.ToolCall) {
                                        stopReason = StopReason.ToolUse;
                                        break;
                                    }
                                }
                                stopReason = StopReason.Other;
                            }
                        }
                        break;
                    case 3540994:
                        if (contentOrNull4.equals("stop")) {
                            stopReason = StopReason.EndTurn;
                        } else {
                            arrayList = arrayList2;
                            if (arrayList instanceof Collection) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (((Part) it.next()) instanceof Part.ToolCall) {
                                        stopReason = StopReason.ToolUse;
                                        break;
                                    }
                                }
                                stopReason = StopReason.Other;
                            } else {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (((Part) it.next()) instanceof Part.ToolCall) {
                                        stopReason = StopReason.ToolUse;
                                        break;
                                    }
                                }
                                stopReason = StopReason.Other;
                            }
                        }
                        break;
                    case 2053138021:
                        if (contentOrNull4.equals("function_call")) {
                            stopReason = StopReason.ToolUse;
                        } else {
                            arrayList = arrayList2;
                            if (arrayList instanceof Collection) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (((Part) it.next()) instanceof Part.ToolCall) {
                                        stopReason = StopReason.ToolUse;
                                        break;
                                    }
                                }
                                stopReason = StopReason.Other;
                            } else {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (((Part) it.next()) instanceof Part.ToolCall) {
                                        stopReason = StopReason.ToolUse;
                                        break;
                                    }
                                }
                                stopReason = StopReason.Other;
                            }
                        }
                        break;
                    default:
                        arrayList = arrayList2;
                        if (arrayList instanceof Collection) {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (((Part) it.next()) instanceof Part.ToolCall) {
                                    stopReason = StopReason.ToolUse;
                                    break;
                                }
                            }
                            stopReason = StopReason.Other;
                        } else {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (((Part) it.next()) instanceof Part.ToolCall) {
                                    stopReason = StopReason.ToolUse;
                                    break;
                                }
                            }
                            stopReason = StopReason.Other;
                        }
                        break;
                }
            } else {
                arrayList = arrayList2;
                if (arrayList instanceof Collection) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((Part) it.next()) instanceof Part.ToolCall) {
                            stopReason = StopReason.ToolUse;
                        }
                    }
                    stopReason = StopReason.Other;
                } else {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((Part) it.next()) instanceof Part.ToolCall) {
                            stopReason = StopReason.ToolUse;
                        }
                    }
                    stopReason = StopReason.Other;
                }
            }
            return LeakedToolMarkup.INSTANCE.repair(new ModelReply(arrayList2, stopReason, parseUsage((JsonElement) jsonObject3.get((Object) "usage"))));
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
        int iIntValue;
        JsonObject jsonObject = el instanceof JsonObject ? (JsonObject) el : null;
        if (jsonObject == null) {
            return null;
        }
        Integer usage$int = parseUsage$int(jsonObject, "prompt_cache_hit_tokens");
        Integer usage$int2 = parseUsage$int(jsonObject, "prompt_cache_miss_tokens");
        Integer usage$int3 = parseUsage$int(jsonObject, "prompt_tokens");
        if (usage$int3 != null) {
            iIntValue = usage$int3.intValue();
        } else {
            if (usage$int == null || usage$int2 == null) {
                return null;
            }
            iIntValue = usage$int2.intValue() + usage$int.intValue();
        }
        int i = iIntValue;
        Integer usage$int4 = parseUsage$int(jsonObject, "completion_tokens");
        int iIntValue2 = usage$int4 != null ? usage$int4.intValue() : 0;
        Object obj = jsonObject.get((Object) "prompt_tokens_details");
        Integer usage$int5 = parseUsage$int(obj instanceof JsonObject ? (JsonObject) obj : null, "cached_tokens");
        int iCoerceAtMost = RangesKt.coerceAtMost(Math.max(usage$int5 != null ? usage$int5.intValue() : 0, usage$int != null ? usage$int.intValue() : 0), i);
        Object obj2 = jsonObject.get((Object) "completion_tokens_details");
        Integer usage$int6 = parseUsage$int(obj2 instanceof JsonObject ? (JsonObject) obj2 : null, "reasoning_tokens");
        return new Usage(i, iIntValue2, iCoerceAtMost, RangesKt.coerceIn(usage$int6 != null ? usage$int6.intValue() : 0, 0, iIntValue2), (usage$int5 == null && usage$int == null) ? false : true);
    }

    private static final Integer parseUsage$int(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object request(String str, List<Message> list, final List<ToolSpec> list2, boolean z, boolean z2, String str2, Continuation<? super Request> continuation) throws ModelError.IllegalHeader {
        ArrayList list3;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, this.model);
        String str3 = this.reasoningEffort;
        if (str3 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "reasoning_effort", str3);
        }
        List<ToolSpec> list4 = list2;
        boolean z3 = !list4.isEmpty();
        int size = list.size();
        if (list.isEmpty()) {
            list3 = CollectionsKt.emptyList();
        } else {
            ListIterator<Message> listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (!listIterator.previous().getUncached()) {
                        listIterator.next();
                        int size2 = list.size() - listIterator.nextIndex();
                        if (size2 == 0) {
                            list3 = CollectionsKt.emptyList();
                            break;
                        }
                        ArrayList arrayList = new ArrayList(size2);
                        while (listIterator.hasNext()) {
                            arrayList.add(listIterator.next());
                        }
                        list3 = arrayList;
                        break;
                    }
                } else {
                    list3 = CollectionsKt.toList(list);
                    break;
                }
            }
        }
        int size3 = size - list3.size();
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, InterfacesKt.DESCRIBED_ROLE, "system");
        JsonElementBuildersKt.put(jsonObjectBuilder2, "content", str);
        List listListOf = CollectionsKt.listOf(jsonObjectBuilder2.build());
        List<Message> list5 = list;
        List listTake = CollectionsKt.take(list5, size3);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList2, serialize((Message) it.next(), z3));
        }
        List<JsonObject> listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList2);
        List listDrop = CollectionsKt.drop(list5, size3);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listDrop.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList3, serialize((Message) it2.next(), z3));
        }
        ArrayList arrayList4 = arrayList3;
        if (getCapabilities().getPromptCaching() == PromptCaching.Explicit) {
            listPlus = withCacheMarks(listPlus);
        }
        jsonObjectBuilder.put("messages", new JsonArray(CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList4)));
        if (!list4.isEmpty()) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "tools", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.request$lambda$16$lambda$14(list2, this, (JsonArrayBuilder) obj);
                }
            });
        }
        if (z) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "stream", Boxing.boxBoolean(true));
            if (z2) {
                JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "stream_options", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.request$lambda$16$lambda$15((JsonObjectBuilder) obj);
                    }
                });
            }
        } else {
            JsonElementBuildersKt.put(jsonObjectBuilder, "stream", Boxing.boxBoolean(false));
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Request.Builder builderHeader = ClientHeadersKt.withHeaders(new Request.Builder().url(this.endpoint), this.headers).header("Accept", z ? "text/event-stream" : "application/json");
        String str4 = str2;
        if (str4 != null && str4.length() != 0) {
            ApiKeyTextKt.headerOrReject(builderHeader, "Authorization", "Bearer " + str2);
        }
        InferenceProtocol inferenceProtocol = InferenceProtocol.Chat;
        CoroutineContext context = continuation.getContext();
        if (context.get(TraceCall.INSTANCE) != null || context.get(ModelHttpAttempts.INSTANCE) != null) {
            builderHeader.tag(InferenceRequest.class, new InferenceRequest(inferenceProtocol, jsonObjectBuild, inferenceProtocol.getProvider()));
        }
        return builderHeader.post(RequestBody.INSTANCE.create(jsonObjectBuild.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }

    private final List<JsonObject> withCacheMarks(List<JsonObject> wire) {
        int iNextIndex;
        ListIterator<JsonObject> listIterator = wire.listIterator(wire.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            JsonObject jsonObjectPrevious = listIterator.previous();
            Set<String> set = MARKABLE_ROLES;
            Object obj = jsonObjectPrevious.get((Object) InterfacesKt.DESCRIBED_ROLE);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (CollectionsKt.contains(set, jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null) && !(jsonObjectPrevious.get((Object) "content") instanceof JsonNull)) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        List<JsonObject> list = wire;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonObject jsonObjectMarked = (JsonObject) obj2;
            if (i == 0 || i == iNextIndex) {
                jsonObjectMarked = marked(jsonObjectMarked);
            }
            arrayList.add(jsonObjectMarked);
            i = i2;
        }
        return arrayList;
    }

    private final JsonObject toolJson(final ToolSpec t) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "function");
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "function", new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiCompatModel$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.toolJson$lambda$23$lambda$22(t, this, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build();
    }
}
