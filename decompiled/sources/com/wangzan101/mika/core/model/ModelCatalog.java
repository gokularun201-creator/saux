package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 >2\u00020\u0001:\u0002=>B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ4\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ4\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0002J\u0012\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018*\u00020\u0015H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000bH\u0002J4\u0010\u001f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@¢\u0006\u0002\u0010\u000fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\f\u0010!\u001a\u00020\"*\u00020#H\u0002J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150%2\u0006\u0010&\u001a\u00020'H\u0082@¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000bH\u0002J\b\u0010.\u001a\u00020\"H\u0002J\b\u0010/\u001a\u00020\"H\u0002J\u0018\u00100\u001a\u0004\u0018\u00010'2\f\u00101\u001a\b\u0012\u0004\u0012\u00020'02H\u0002J\u001a\u00103\u001a\u0004\u0018\u0001042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000bH\u0002J\u0016\u00106\u001a\u0004\u0018\u00010\u000b*\u00020\u00152\u0006\u00107\u001a\u00020\u000bH\u0002J\u0016\u00108\u001a\u0004\u0018\u00010\u0015*\u00020\u00152\u0006\u00107\u001a\u00020\u000bH\u0002J\u001b\u00109\u001a\u0004\u0018\u00010\u001e*\u00020\u00152\u0006\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010:J\u001b\u0010;\u001a\u0004\u0018\u00010,*\u00020\u00152\u0006\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010<R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelCatalog;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "json", "Lkotlinx/serialization/json/Json;", "openAiCompat", "Lcom/wangzan101/mika/core/model/ModelListResult;", "baseUrl", "", VoiceVendors.F_API_KEY, "headers", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anthropic", "gemini", "openAiModel", "Lcom/wangzan101/mika/core/model/ListedModel;", "o", "Lkotlinx/serialization/json/JsonObject;", "anthropicModel", "anthropicEfforts", "", "effort", "types", "supportedKeys", "geminiModel", "isCloudflareWorkersAi", "", "cloudflareWorkersAi", "cloudflareModel", "asFailure", "Lcom/wangzan101/mika/core/model/ModelListResult$Failed;", "", "fetch", "Lkotlin/Result;", "req", "Lokhttp3/Request;", "fetch-gIAlu-s", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failureFor", NotificationCompat.CATEGORY_STATUS, "", "body", "badUrl", "illegalKey", "buildRequest", "build", "Lkotlin/Function0;", "endpoint", "Lokhttp3/HttpUrl;", "path", "str", "k", "obj", "bool", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Boolean;", "int", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "Failure", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelCatalog {

    @Deprecated
    public static final int MAX_PAGES = 10;
    private final OkHttpClient http;
    private final Json json;
    private static final Companion Companion = new Companion(null);
    private static final List<String> EFFORT_ORDER = CollectionsKt.listOf((Object[]) new String[]{"low", "medium", "high", "xhigh", "max"});
    private static final Set<String> CHAT_TYPES = SetsKt.setOf((Object[]) new String[]{"chat", "llm", "language", "text", "vlm", "code"});
    private static final Set<String> NON_CHAT_TYPES = SetsKt.setOf((Object[]) new String[]{"embedding", "embeddings", "rerank", "reranker", "image", "images", "video", AudioCapabilityKt.AUDIO, "tts", "stt", "asr", "speech", "transcription", "moderation"});

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.ModelCatalog$anthropic$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {0, 0, 0, 0, 0, 0}, l = {185}, m = "anthropic", n = {VoiceVendors.F_API_KEY, "headers", "$this$anthropic_u24lambda_u2415", McpCategory.ALL, "base", "after"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCatalog.this.anthropic(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.ModelCatalog$cloudflareWorkersAi$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {0}, l = {329}, m = "cloudflareWorkersAi", n = {"$this$cloudflareWorkersAi_u24lambda_u2468"}, s = {"L$0"})
    static final class C13851 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13851(Continuation<? super C13851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCatalog.this.cloudflareWorkersAi(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.ModelCatalog$gemini$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {0, 0, 0, 0, 0, 0}, l = {204}, m = "gemini", n = {VoiceVendors.F_API_KEY, "headers", "$this$gemini_u24lambda_u2425", McpCategory.ALL, "base", HelperHandoff.KEY_TOKEN}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C13861 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C13861(Continuation<? super C13861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCatalog.this.gemini(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.ModelCatalog$openAiCompat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {0, 0, 0, 0, 1}, l = {159, 169}, m = "openAiCompat", n = {"baseUrl", VoiceVendors.F_API_KEY, "headers", "$this$openAiCompat_u24lambda_u246", "$this$openAiCompat_u24lambda_u246"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C13871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13871(Continuation<? super C13871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCatalog.this.openAiCompat(null, null, null, this);
        }
    }

    public ModelCatalog(OkHttpClient http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.http = http;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.ModelCatalog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelCatalog.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object openAiCompat$default(ModelCatalog modelCatalog, String str, String str2, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return modelCatalog.openAiCompat(str, str2, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0093  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x0105  */
    /* JADX WARN: Code duplicated, block: B:51:0x010f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:55:0x011a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object openAiCompat(String str, final String str2, final Map<String, String> map, Continuation<? super ModelListResult> continuation) {
        C13871 c13871;
        final HttpUrl httpUrlEndpoint;
        Request requestBuildRequest;
        Object objM7746fetchgIAlus;
        Throwable thM9752exceptionOrNullimpl;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonArray jsonArray;
        ArrayList arrayList;
        HashSet hashSet;
        ArrayList arrayList2;
        JsonObject jsonObject2;
        ListedModel listedModelOpenAiModel;
        if (continuation instanceof C13871) {
            c13871 = (C13871) continuation;
            if ((c13871.label & Integer.MIN_VALUE) != 0) {
                c13871.label -= Integer.MIN_VALUE;
            } else {
                c13871 = new C13871(continuation);
            }
        } else {
            c13871 = new C13871(continuation);
        }
        Object objCloudflareWorkersAi = c13871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13871.label;
        if (i != 0) {
            if (i == 1) {
                this = (ModelCatalog) c13871.L$3;
                map = (Map) c13871.L$2;
                str2 = (String) c13871.L$1;
                str = (String) c13871.L$0;
                ResultKt.throwOnFailure(objCloudflareWorkersAi);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (ModelCatalog) c13871.L$0;
                ResultKt.throwOnFailure(objCloudflareWorkersAi);
                objM7746fetchgIAlus = ((Result) objCloudflareWorkersAi).getValue();
            }
            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM7746fetchgIAlus);
            if (thM9752exceptionOrNullimpl != null) {
                return this.asFailure(thM9752exceptionOrNullimpl);
            }
            jsonObject = (JsonObject) objM7746fetchgIAlus;
            jsonElement = (JsonElement) jsonObject.get((Object) McpCategory.DATA);
            if (jsonElement == null) {
                jsonElement = (JsonElement) jsonObject.get((Object) "models");
            }
            if (jsonElement instanceof JsonArray) {
                jsonArray = (JsonArray) jsonElement;
            } else {
                jsonArray = null;
            }
            if (jsonArray == null) {
                return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
            }
            arrayList = new ArrayList();
            for (JsonElement jsonElement2 : jsonArray) {
                if (jsonElement2 instanceof JsonObject) {
                    jsonObject2 = (JsonObject) jsonElement2;
                } else {
                    jsonObject2 = null;
                }
                if (jsonObject2 != null) {
                    listedModelOpenAiModel = this.openAiModel(jsonObject2);
                } else {
                    listedModelOpenAiModel = null;
                }
                if (listedModelOpenAiModel != null) {
                    arrayList.add(listedModelOpenAiModel);
                }
            }
            hashSet = new HashSet();
            arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add(((ListedModel) obj).getId())) {
                    arrayList2.add(obj);
                }
            }
            return new ModelListResult.Ok(arrayList2);
        }
        ResultKt.throwOnFailure(objCloudflareWorkersAi);
        if (isCloudflareWorkersAi(str)) {
            c13871.L$0 = str;
            c13871.L$1 = str2;
            c13871.L$2 = map;
            c13871.L$3 = this;
            c13871.label = 1;
            objCloudflareWorkersAi = cloudflareWorkersAi(str, str2, map, c13871);
            if (objCloudflareWorkersAi == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        httpUrlEndpoint = this.endpoint(str, "/models");
        if (httpUrlEndpoint == null) {
            return this.badUrl();
        }
        requestBuildRequest = this.buildRequest(new Function0() { // from class: com.wangzan101.mika.core.model.ModelCatalog$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ModelCatalog.openAiCompat$lambda$6$lambda$2(httpUrlEndpoint, map, str2);
            }
        });
        if (requestBuildRequest == null) {
            return this.illegalKey();
        }
        c13871.L$0 = this;
        c13871.L$1 = null;
        c13871.L$2 = null;
        c13871.L$3 = null;
        c13871.label = 2;
        objM7746fetchgIAlus = this.m7746fetchgIAlus(requestBuildRequest, c13871);
        if (objM7746fetchgIAlus == coroutine_suspended) {
            return coroutine_suspended;
        }
        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM7746fetchgIAlus);
        if (thM9752exceptionOrNullimpl != null) {
            return this.asFailure(thM9752exceptionOrNullimpl);
        }
        jsonObject = (JsonObject) objM7746fetchgIAlus;
        jsonElement = (JsonElement) jsonObject.get((Object) McpCategory.DATA);
        if (jsonElement == null) {
            jsonElement = (JsonElement) jsonObject.get((Object) "models");
        }
        if (jsonElement instanceof JsonArray) {
            jsonArray = (JsonArray) jsonElement;
        } else {
            jsonArray = null;
        }
        if (jsonArray == null) {
            return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
        }
        arrayList = new ArrayList();
        while (r8.hasNext()) {
            if (jsonElement2 instanceof JsonObject) {
                jsonObject2 = (JsonObject) jsonElement2;
            } else {
                jsonObject2 = null;
            }
            if (jsonObject2 != null) {
                listedModelOpenAiModel = this.openAiModel(jsonObject2);
            } else {
                listedModelOpenAiModel = null;
            }
            if (listedModelOpenAiModel != null) {
                arrayList.add(listedModelOpenAiModel);
            }
        }
        hashSet = new HashSet();
        arrayList2 = new ArrayList();
        while (r7.hasNext()) {
            if (hashSet.add(((ListedModel) obj).getId())) {
                arrayList2.add(obj);
            }
        }
        return new ModelListResult.Ok(arrayList2);
        ModelListResult modelListResult = (ModelListResult) objCloudflareWorkersAi;
        if ((modelListResult instanceof ModelListResult.Ok) && !((ModelListResult.Ok) modelListResult).getModels().isEmpty()) {
            return modelListResult;
        }
        httpUrlEndpoint = this.endpoint(str, "/models");
        if (httpUrlEndpoint == null) {
            return this.badUrl();
        }
        requestBuildRequest = this.buildRequest(new Function0() { // from class: com.wangzan101.mika.core.model.ModelCatalog$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ModelCatalog.openAiCompat$lambda$6$lambda$2(httpUrlEndpoint, map, str2);
            }
        });
        if (requestBuildRequest == null) {
            return this.illegalKey();
        }
        c13871.L$0 = this;
        c13871.L$1 = null;
        c13871.L$2 = null;
        c13871.L$3 = null;
        c13871.label = 2;
        objM7746fetchgIAlus = this.m7746fetchgIAlus(requestBuildRequest, c13871);
        if (objM7746fetchgIAlus == coroutine_suspended) {
            return coroutine_suspended;
        }
        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM7746fetchgIAlus);
        if (thM9752exceptionOrNullimpl != null) {
            return this.asFailure(thM9752exceptionOrNullimpl);
        }
        jsonObject = (JsonObject) objM7746fetchgIAlus;
        jsonElement = (JsonElement) jsonObject.get((Object) McpCategory.DATA);
        if (jsonElement == null) {
            jsonElement = (JsonElement) jsonObject.get((Object) "models");
        }
        if (jsonElement instanceof JsonArray) {
            jsonArray = (JsonArray) jsonElement;
        } else {
            jsonArray = null;
        }
        if (jsonArray == null) {
            return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
        }
        arrayList = new ArrayList();
        while (r8.hasNext()) {
            if (jsonElement2 instanceof JsonObject) {
                jsonObject2 = (JsonObject) jsonElement2;
            } else {
                jsonObject2 = null;
            }
            if (jsonObject2 != null) {
                listedModelOpenAiModel = this.openAiModel(jsonObject2);
            } else {
                listedModelOpenAiModel = null;
            }
            if (listedModelOpenAiModel != null) {
                arrayList.add(listedModelOpenAiModel);
            }
        }
        hashSet = new HashSet();
        arrayList2 = new ArrayList();
        while (r7.hasNext()) {
            if (hashSet.add(((ListedModel) obj).getId())) {
                arrayList2.add(obj);
            }
        }
        return new ModelListResult.Ok(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request openAiCompat$lambda$6$lambda$2(HttpUrl httpUrl, Map map, String str) throws ModelError.IllegalHeader {
        Request.Builder builderWithHeaders = ClientHeadersKt.withHeaders(new Request.Builder().url(httpUrl).get(), map);
        String str2 = str;
        if (str2 != null && str2.length() != 0) {
            ApiKeyTextKt.headerOrReject(builderWithHeaders, "Authorization", "Bearer " + str);
        }
        return builderWithHeaders.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object anthropic$default(ModelCatalog modelCatalog, String str, String str2, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return modelCatalog.anthropic(str, str2, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0093  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x0106  */
    /* JADX WARN: Code duplicated, block: B:40:0x011c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0128  */
    /* JADX WARN: Code duplicated, block: B:43:0x012b  */
    /* JADX WARN: Code duplicated, block: B:45:0x012e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0133  */
    /* JADX WARN: Code duplicated, block: B:48:0x0136  */
    /* JADX WARN: Code duplicated, block: B:59:0x017b  */
    /* JADX WARN: Code duplicated, block: B:63:0x019a  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00dc -> B:29:0x00e1). Please report as a decompilation issue!!! */
    public final Object anthropic(String str, String str2, Map<String, String> map, Continuation<? super ModelListResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
        int i;
        int i2;
        HttpUrl httpUrl;
        List list;
        final String str3;
        AnonymousClass1 anonymousClass2;
        final Map<String, String> map2;
        HashSet hashSet;
        ArrayList arrayList;
        HttpUrl.Builder builderAddQueryParameter;
        Request requestBuildRequest;
        Object objM7746fetchgIAlus;
        String str4;
        Object value;
        JsonArray jsonArray;
        HashSet hashSet2;
        ArrayList arrayList2;
        JsonObject jsonObject;
        ListedModel listedModelAnthropicModel;
        ModelCatalog modelCatalog = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = modelCatalog.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = modelCatalog.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        int i4 = 1;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            HttpUrl httpUrlEndpoint = modelCatalog.endpoint(str, "/v1/models");
            if (httpUrlEndpoint == null) {
                return badUrl();
            }
            ArrayList arrayList3 = new ArrayList();
            objectRef = new Ref.ObjectRef();
            i = 10;
            i2 = 0;
            httpUrl = httpUrlEndpoint;
            list = arrayList3;
            str3 = str2;
            anonymousClass2 = anonymousClass1;
            map2 = map;
            if (i2 < i) {
                builderAddQueryParameter = httpUrl.newBuilder().addQueryParameter("limit", "1000");
                if (objectRef.element != 0) {
                    builderAddQueryParameter.addQueryParameter("after_id", (String) objectRef.element);
                }
                final HttpUrl httpUrlBuild = builderAddQueryParameter.build();
                requestBuildRequest = modelCatalog.buildRequest(new Function0() { // from class: com.wangzan101.mika.core.model.ModelCatalog$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelCatalog.anthropic$lambda$15$lambda$13$lambda$8(httpUrlBuild, map2, str3);
                    }
                });
                if (requestBuildRequest == null) {
                    return modelCatalog.illegalKey();
                }
                anonymousClass2.L$0 = str3;
                anonymousClass2.L$1 = map2;
                anonymousClass2.L$2 = modelCatalog;
                anonymousClass2.L$3 = list;
                anonymousClass2.L$4 = httpUrl;
                anonymousClass2.L$5 = objectRef;
                anonymousClass2.I$0 = i;
                anonymousClass2.I$1 = i2;
                anonymousClass2.label = i4;
                objM7746fetchgIAlus = modelCatalog.m7746fetchgIAlus(requestBuildRequest, anonymousClass2);
                if (objM7746fetchgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str4 = str3;
                value = objM7746fetchgIAlus;
            } else {
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (hashSet.add(((ListedModel) obj2).getId())) {
                        arrayList.add(obj2);
                    }
                }
                return new ModelListResult.Ok(arrayList);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = anonymousClass1.I$1;
            int i6 = anonymousClass1.I$0;
            objectRef = (Ref.ObjectRef) anonymousClass1.L$5;
            HttpUrl httpUrl2 = (HttpUrl) anonymousClass1.L$4;
            List list2 = (List) anonymousClass1.L$3;
            ModelCatalog modelCatalog2 = (ModelCatalog) anonymousClass1.L$2;
            Map<String, String> map3 = (Map) anonymousClass1.L$1;
            str4 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            value = ((Result) obj).getValue();
            i2 = i5;
            modelCatalog = modelCatalog2;
            httpUrl = httpUrl2;
            i = i6;
            anonymousClass2 = anonymousClass1;
            map2 = map3;
            list = list2;
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(value);
        if (thM9752exceptionOrNullimpl == null) {
            return modelCatalog.asFailure(thM9752exceptionOrNullimpl);
        }
        JsonObject jsonObject2 = (JsonObject) value;
        Object obj3 = jsonObject2.get((Object) McpCategory.DATA);
        if (obj3 instanceof JsonArray) {
            jsonArray = (JsonArray) obj3;
        } else {
            jsonArray = null;
        }
        if (jsonArray == null) {
            return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
        }
        List list3 = list;
        ArrayList arrayList4 = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            if (jsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElement;
            } else {
                jsonObject = null;
            }
            if (jsonObject != null) {
                listedModelAnthropicModel = modelCatalog.anthropicModel(jsonObject);
            } else {
                listedModelAnthropicModel = null;
            }
            if (listedModelAnthropicModel != null) {
                arrayList4.add(listedModelAnthropicModel);
            }
        }
        CollectionsKt.addAll(list3, arrayList4);
        objectRef.element = modelCatalog.str(jsonObject2, "last_id");
        i4 = 1;
        if (Intrinsics.areEqual(modelCatalog.bool(jsonObject2, "has_more"), Boxing.boxBoolean(true)) || objectRef.element == 0) {
            hashSet2 = new HashSet();
            arrayList2 = new ArrayList();
            for (Object obj4 : list) {
                if (hashSet2.add(((ListedModel) obj4).getId())) {
                    arrayList2.add(obj4);
                }
            }
            return new ModelListResult.Ok(arrayList2);
        }
        i2++;
        str3 = str4;
        if (i2 < i) {
            builderAddQueryParameter = httpUrl.newBuilder().addQueryParameter("limit", "1000");
            if (objectRef.element != 0) {
                builderAddQueryParameter.addQueryParameter("after_id", (String) objectRef.element);
            }
            final HttpUrl httpUrlBuild2 = builderAddQueryParameter.build();
            requestBuildRequest = modelCatalog.buildRequest(new Function0() { // from class: com.wangzan101.mika.core.model.ModelCatalog$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ModelCatalog.anthropic$lambda$15$lambda$13$lambda$8(httpUrlBuild2, map2, str3);
                }
            });
            if (requestBuildRequest == null) {
                return modelCatalog.illegalKey();
            }
            anonymousClass2.L$0 = str3;
            anonymousClass2.L$1 = map2;
            anonymousClass2.L$2 = modelCatalog;
            anonymousClass2.L$3 = list;
            anonymousClass2.L$4 = httpUrl;
            anonymousClass2.L$5 = objectRef;
            anonymousClass2.I$0 = i;
            anonymousClass2.I$1 = i2;
            anonymousClass2.label = i4;
            objM7746fetchgIAlus = modelCatalog.m7746fetchgIAlus(requestBuildRequest, anonymousClass2);
            if (objM7746fetchgIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str3;
            value = objM7746fetchgIAlus;
            Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(value);
            if (thM9752exceptionOrNullimpl2 == null) {
                return modelCatalog.asFailure(thM9752exceptionOrNullimpl2);
            }
            JsonObject jsonObject3 = (JsonObject) value;
            Object obj5 = jsonObject3.get((Object) McpCategory.DATA);
            if (obj5 instanceof JsonArray) {
                jsonArray = (JsonArray) obj5;
            } else {
                jsonArray = null;
            }
            if (jsonArray == null) {
                return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
            }
            List list4 = list;
            ArrayList arrayList5 = new ArrayList();
            while (r12.hasNext()) {
                if (jsonElement instanceof JsonObject) {
                    jsonObject = (JsonObject) jsonElement;
                } else {
                    jsonObject = null;
                }
                if (jsonObject != null) {
                    listedModelAnthropicModel = modelCatalog.anthropicModel(jsonObject);
                } else {
                    listedModelAnthropicModel = null;
                }
                if (listedModelAnthropicModel != null) {
                    arrayList5.add(listedModelAnthropicModel);
                }
            }
            CollectionsKt.addAll(list4, arrayList5);
            objectRef.element = modelCatalog.str(jsonObject3, "last_id");
            i4 = 1;
            if (Intrinsics.areEqual(modelCatalog.bool(jsonObject3, "has_more"), Boxing.boxBoolean(true))) {
            }
            hashSet2 = new HashSet();
            arrayList2 = new ArrayList();
            while (r2.hasNext()) {
                if (hashSet2.add(((ListedModel) obj4).getId())) {
                    arrayList2.add(obj4);
                }
            }
            return new ModelListResult.Ok(arrayList2);
        }
        hashSet = new HashSet();
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            if (hashSet.add(((ListedModel) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        return new ModelListResult.Ok(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request anthropic$lambda$15$lambda$13$lambda$8(HttpUrl httpUrl, Map map, String str) {
        return ApiKeyTextKt.headerOrReject(ClientHeadersKt.withHeaders(new Request.Builder().url(httpUrl).get(), map), "x-api-key", str).header("anthropic-version", "2023-06-01").build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object gemini$default(ModelCatalog modelCatalog, String str, String str2, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return modelCatalog.gemini(str, str2, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0093  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    /* JADX WARN: Code duplicated, block: B:42:0x0124  */
    /* JADX WARN: Code duplicated, block: B:43:0x0127  */
    /* JADX WARN: Code duplicated, block: B:45:0x012a  */
    /* JADX WARN: Code duplicated, block: B:46:0x012f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x0146  */
    /* JADX WARN: Code duplicated, block: B:55:0x0151  */
    /* JADX WARN: Code duplicated, block: B:58:0x0158  */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00dc -> B:29:0x00e1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object gemini(java.lang.String r19, java.lang.String r20, java.util.Map<java.lang.String, java.lang.String> r21, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.model.ModelListResult> r22) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.model.ModelCatalog.gemini(java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request gemini$lambda$25$lambda$23$lambda$17(HttpUrl httpUrl, Map map, String str) {
        return ApiKeyTextKt.headerOrReject(ClientHeadersKt.withHeaders(new Request.Builder().url(httpUrl).get(), map), "x-goog-api-key", str).build();
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0279  */
    /* JADX WARN: Code duplicated, block: B:214:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:239:0x035b A[LOOP:6: B:217:0x0302->B:239:0x035b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:328:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:332:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:334:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:337:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:338:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:341:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:343:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:345:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:346:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:348:0x0502  */
    /* JADX WARN: Code duplicated, block: B:351:0x050b  */
    /* JADX WARN: Code duplicated, block: B:353:0x050e  */
    /* JADX WARN: Code duplicated, block: B:385:0x0367 A[EDGE_INSN: B:385:0x0367->B:241:0x0367 BREAK  A[LOOP:6: B:217:0x0302->B:239:0x035b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0136  */
    private final ListedModel openAiModel(JsonObject o) {
        ArrayList arrayList;
        JsonElement jsonElement;
        ArrayList arrayListSplit$default;
        String str;
        String strSubstringAfter$default;
        ArrayList arrayList2;
        JsonElement jsonElement2;
        ArrayList arrayList3;
        List listDistinct;
        List list;
        ModelEndpoint modelEndpoint;
        Boolean bool;
        JsonObject jsonObjectObj;
        String str2;
        Boolean bool2;
        Boolean boolValueOf;
        boolean z;
        Integer num;
        Boolean bool3;
        Boolean bool4;
        JsonObject jsonObjectObj2;
        List listEmptyList;
        String str3;
        String lowerCase;
        Boolean bool5;
        boolean z2;
        Set<String> setKeySet;
        ModelEndpoint modelEndpoint2;
        Iterator<ModelProtocol> it;
        String contentOrNull;
        String string;
        String contentOrNull2;
        JsonElement jsonElement3;
        JsonObject jsonObjectObj3;
        String str4;
        String str5 = str(o, "visibility");
        if (str5 != null) {
            if (!Intrinsics.areEqual(str5, "list")) {
                return null;
            }
            Unit unit = Unit.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
        }
        String str6 = str(o, "id");
        if (str6 == null) {
            str6 = str(o, "slug");
        }
        if (str6 != null) {
            String str7 = !StringsKt.isBlank(str6) ? str6 : null;
            if (str7 != null) {
                Object obj = o.get("architecture");
                JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
                JsonElement jsonElement4 = jsonObject != null ? (JsonElement) jsonObject.get("input_modalities") : null;
                JsonArray jsonArray = jsonElement4 instanceof JsonArray ? (JsonArray) jsonElement4 : null;
                if (jsonArray != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (JsonElement jsonElement5 : jsonArray) {
                        JsonPrimitive jsonPrimitive = jsonElement5 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement5 : null;
                        String contentOrNull3 = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                        if (contentOrNull3 != null) {
                            arrayList4.add(contentOrNull3);
                        }
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                String strSubstringBefore$default = (jsonObject == null || (str4 = str(jsonObject, "modality")) == null) ? null : StringsKt.substringBefore$default(str4, "->", (String) null, 2, (Object) null);
                if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get("output_modalities")) == null) {
                    JsonObject jsonObjectObj4 = obj(o, "modalities");
                    jsonElement = jsonObjectObj4 != null ? (JsonElement) jsonObjectObj4.get("output") : null;
                }
                JsonArray jsonArray2 = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
                if (jsonArray2 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (JsonElement jsonElement6 : jsonArray2) {
                        JsonPrimitive jsonPrimitive2 = jsonElement6 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement6 : null;
                        String contentOrNull4 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                        if (contentOrNull4 != null) {
                            arrayList5.add(contentOrNull4);
                        }
                    }
                    arrayListSplit$default = arrayList5;
                } else if (jsonObject == null || (str = str(jsonObject, "modality")) == null) {
                    arrayListSplit$default = null;
                } else {
                    if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "->", false, 2, (Object) null)) {
                        str = null;
                    }
                    if (str == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str, "->", (String) null, 2, (Object) null)) == null) {
                        arrayListSplit$default = null;
                    } else {
                        arrayListSplit$default = StringsKt.split$default((CharSequence) strSubstringAfter$default, new char[]{'+'}, false, 0, 6, (Object) null);
                    }
                }
                Object obj2 = o.get("supported_parameters");
                JsonArray jsonArray3 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                if (jsonArray3 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    for (JsonElement jsonElement7 : jsonArray3) {
                        JsonPrimitive jsonPrimitive3 = jsonElement7 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement7 : null;
                        String contentOrNull5 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                        if (contentOrNull5 != null) {
                            arrayList6.add(contentOrNull5);
                        }
                    }
                    arrayList2 = arrayList6;
                } else {
                    arrayList2 = null;
                }
                Object obj3 = o.get("capabilities");
                JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                JsonObject jsonObjectObj5 = obj(o, "modalities");
                if (jsonObjectObj5 == null || (jsonElement2 = (JsonElement) jsonObjectObj5.get("input")) == null) {
                    jsonElement2 = (JsonElement) o.get("input_modalities");
                }
                JsonArray jsonArray4 = jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null;
                if (jsonArray4 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    for (JsonElement jsonElement8 : jsonArray4) {
                        JsonPrimitive jsonPrimitive4 = jsonElement8 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement8 : null;
                        String contentOrNull6 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                        if (contentOrNull6 != null) {
                            arrayList7.add(contentOrNull6);
                        }
                    }
                    arrayList3 = arrayList7;
                } else {
                    arrayList3 = null;
                }
                JsonElement jsonElement9 = (JsonElement) o.get("supported_reasoning_levels");
                if (jsonElement9 == null) {
                    jsonElement9 = (jsonObject2 == null || (jsonObjectObj3 = obj(jsonObject2, "reasoning")) == null) ? null : (JsonElement) jsonObjectObj3.get("effort");
                    if (jsonElement9 == null) {
                        JsonObject jsonObjectObj6 = obj(o, "effort");
                        jsonElement9 = jsonObjectObj6 != null ? (JsonElement) jsonObjectObj6.get("supported_levels") : null;
                    }
                }
                JsonArray jsonArray5 = jsonElement9 instanceof JsonArray ? (JsonArray) jsonElement9 : null;
                if (jsonArray5 != null) {
                    ArrayList arrayList8 = new ArrayList();
                    Iterator<JsonElement> it2 = jsonArray5.iterator();
                    while (it2.hasNext()) {
                        JsonElement next = it2.next();
                        JsonObject jsonObject3 = next instanceof JsonObject ? (JsonObject) next : null;
                        if (jsonObject3 != null && (jsonElement3 = (JsonElement) jsonObject3.get((Object) "effort")) != null) {
                            next = jsonElement3;
                        }
                        JsonPrimitive jsonPrimitive5 = next instanceof JsonPrimitive ? (JsonPrimitive) next : null;
                        if (jsonPrimitive5 == null) {
                            string = null;
                        } else {
                            if (!jsonPrimitive5.getIsString()) {
                                jsonPrimitive5 = null;
                            }
                            if (jsonPrimitive5 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null || (string = StringsKt.trim((CharSequence) contentOrNull2).toString()) == null || string.length() <= 0) {
                                string = null;
                            }
                        }
                        if (string != null) {
                            arrayList8.add(string);
                        }
                    }
                    listDistinct = CollectionsKt.distinct(arrayList8);
                } else {
                    listDistinct = null;
                }
                JsonObject jsonObjectObj7 = obj(o, "api");
                Object obj4 = o.get("supported_endpoints");
                JsonArray jsonArray6 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
                if (jsonArray6 != null) {
                    ArrayList arrayList9 = new ArrayList();
                    Iterator<JsonElement> it3 = jsonArray6.iterator();
                    while (it3.hasNext()) {
                        JsonElement next2 = it3.next();
                        Iterator<JsonElement> it4 = it3;
                        JsonPrimitive jsonPrimitive6 = next2 instanceof JsonPrimitive ? (JsonPrimitive) next2 : null;
                        ModelProtocol modelProtocolOfPath = (jsonPrimitive6 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive6)) == null) ? null : ModelProtocol.INSTANCE.ofPath(contentOrNull);
                        if (modelProtocolOfPath != null) {
                            arrayList9.add(modelProtocolOfPath);
                        }
                        it3 = it4;
                    }
                    List listDistinct2 = CollectionsKt.distinct(arrayList9);
                    if (listDistinct2 == null || listDistinct2.isEmpty()) {
                        list = null;
                    } else {
                        list = listDistinct2;
                    }
                } else {
                    list = null;
                }
                if (jsonObjectObj7 != null) {
                    Iterator<ModelProtocol> it5 = ModelProtocol.getEntries().iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            listDistinct = listDistinct;
                            str7 = str7;
                            modelEndpoint2 = null;
                            break;
                        }
                        ModelProtocol next3 = it5.next();
                        JsonObject jsonObjectObj8 = obj(jsonObjectObj7, next3.getWire());
                        if (jsonObjectObj8 == null) {
                            it = it5;
                        } else {
                            it = it5;
                            String str8 = str(jsonObjectObj8, "base_url");
                            if (str8 != null) {
                                if (StringsKt.isBlank(str8)) {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    listDistinct = listDistinct;
                                    str7 = str7;
                                    JsonObject jsonObjectObj9 = obj(jsonObjectObj8, "compatibility");
                                    modelEndpoint2 = new ModelEndpoint(next3, str8, jsonObjectObj9 != null ? str(jsonObjectObj9, "reasoning_field") : null);
                                }
                                if (modelEndpoint2 != null) {
                                    break;
                                }
                                it5 = it;
                                listDistinct = listDistinct;
                                str7 = str7;
                            }
                        }
                        modelEndpoint2 = null;
                        if (modelEndpoint2 != null) {
                            break;
                            break;
                        }
                        it5 = it;
                        listDistinct = listDistinct;
                        str7 = str7;
                    }
                    modelEndpoint = modelEndpoint2;
                } else {
                    listDistinct = listDistinct;
                    str7 = str7;
                    modelEndpoint = null;
                }
                String str9 = str(o, "name");
                if (str9 == null) {
                    str9 = str(o, "display_name");
                }
                if (str9 == null) {
                    str9 = "";
                }
                if (arrayList2 != null) {
                    bool = Boolean.valueOf(arrayList2.contains("tools"));
                } else {
                    bool = (jsonObject2 == null || (jsonObjectObj = obj(jsonObject2, "tools")) == null) ? null : bool(jsonObjectObj, "supported");
                    if (bool == null) {
                        bool = jsonObject2 != null ? bool(jsonObject2, "function_calling") : null;
                        if (bool == null) {
                            bool = jsonObject2 != null ? bool(jsonObject2, "tool_calls") : null;
                        }
                    }
                }
                if (arrayList != null) {
                    str2 = str9;
                    boolValueOf = Boolean.valueOf(arrayList.contains("image"));
                    bool2 = bool;
                } else if (arrayList3 == null) {
                    str2 = str9;
                    bool2 = bool;
                    boolValueOf = strSubstringBefore$default != null ? Boolean.valueOf(StringsKt.contains$default((CharSequence) strSubstringBefore$default, (CharSequence) "image", false, 2, (Object) null)) : null;
                    if (boolValueOf == null && (boolValueOf = bool(o, "supports_image_in")) == null) {
                        boolValueOf = jsonObject2 != null ? bool(jsonObject2, "vision") : null;
                    }
                } else {
                    ArrayList arrayList10 = arrayList3;
                    if ((arrayList10 instanceof Collection) && arrayList10.isEmpty()) {
                        str2 = str9;
                        bool2 = bool;
                        z = false;
                    } else {
                        Iterator it6 = arrayList10.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                String str10 = (String) it6.next();
                                if (Intrinsics.areEqual(str10, "image")) {
                                    str2 = str9;
                                    bool2 = bool;
                                } else {
                                    str2 = str9;
                                    Iterator it7 = it6;
                                    bool2 = bool;
                                    if (!StringsKt.startsWith$default(str10, "image/", false, 2, (Object) null)) {
                                        it6 = it7;
                                        bool = bool2;
                                        str9 = str2;
                                    }
                                }
                                z = true;
                            } else {
                                str2 = str9;
                                bool2 = bool;
                                z = false;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                Integer numM7747int = m7747int(o, "context_length");
                if (numM7747int == null && (numM7747int = m7747int(o, "context_window")) == null && (numM7747int = m7747int(o, "max_context_length")) == null) {
                    JsonObject jsonObjectObj10 = obj(o, "limit");
                    if (jsonObjectObj10 != null) {
                        numM7747int = m7747int(jsonObjectObj10, "context");
                        num = numM7747int;
                    } else {
                        num = null;
                    }
                } else {
                    num = numM7747int;
                }
                if (arrayList2 == null) {
                    bool3 = (jsonObject2 == null || (jsonObjectObj2 = obj(jsonObject2, "reasoning")) == null) ? null : bool(jsonObjectObj2, "supported");
                    if (bool3 == null && (bool3 = bool(o, "supports_reasoning")) == null) {
                        if (jsonArray5 != null) {
                            bool3 = Boolean.valueOf(!jsonArray5.isEmpty());
                        } else {
                            bool4 = null;
                        }
                    }
                    if (modelEndpoint != null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        if (jsonObjectObj7 != null || (setKeySet = jsonObjectObj7.keySet()) == null) {
                            listEmptyList = null;
                        } else {
                            listEmptyList = CollectionsKt.toList(setKeySet);
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    List list2 = listEmptyList;
                    str3 = str(o, "type");
                    if (str3 != null) {
                        lowerCase = str3.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    if (CollectionsKt.contains(CHAT_TYPES, lowerCase)) {
                        z2 = true;
                    } else {
                        if (CollectionsKt.contains(NON_CHAT_TYPES, lowerCase)) {
                            if (arrayListSplit$default != null) {
                                if (arrayListSplit$default.contains("text")) {
                                    arrayListSplit$default = null;
                                }
                                if (arrayListSplit$default != null) {
                                    z2 = false;
                                }
                                return new ListedModel(str7, str2, bool2, boolValueOf, num, bool4, modelEndpoint, list2, bool5, listDistinct, null, list, 1024, null);
                            }
                            bool5 = null;
                            return new ListedModel(str7, str2, bool2, boolValueOf, num, bool4, modelEndpoint, list2, bool5, listDistinct, null, list, 1024, null);
                        }
                        z2 = false;
                    }
                    bool5 = z2;
                    return new ListedModel(str7, str2, bool2, boolValueOf, num, bool4, modelEndpoint, list2, bool5, listDistinct, null, list, 1024, null);
                }
                bool3 = Boolean.valueOf(arrayList2.contains("reasoning") || arrayList2.contains("include_reasoning"));
                bool4 = bool3;
                if (modelEndpoint != null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    if (jsonObjectObj7 != null) {
                        listEmptyList = null;
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                }
                List list3 = listEmptyList;
                str3 = str(o, "type");
                if (str3 != null) {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (CollectionsKt.contains(CHAT_TYPES, lowerCase)) {
                    z2 = true;
                } else {
                    if (CollectionsKt.contains(NON_CHAT_TYPES, lowerCase)) {
                        if (arrayListSplit$default != null) {
                            if (arrayListSplit$default.contains("text")) {
                                arrayListSplit$default = null;
                            }
                            if (arrayListSplit$default != null) {
                                z2 = false;
                            }
                            return new ListedModel(str7, str2, bool2, boolValueOf, num, bool4, modelEndpoint, list3, bool5, listDistinct, null, list, 1024, null);
                        }
                        bool5 = null;
                        return new ListedModel(str7, str2, bool2, boolValueOf, num, bool4, modelEndpoint, list3, bool5, listDistinct, null, list, 1024, null);
                    }
                    z2 = false;
                }
                bool5 = z2;
                return new ListedModel(str7, str2, bool2, boolValueOf, num, bool4, modelEndpoint, list3, bool5, listDistinct, null, list, 1024, null);
            }
        }
        return null;
    }

    private final ListedModel anthropicModel(JsonObject o) {
        JsonObject jsonObjectObj;
        String str = str(o, "id");
        List<String> listAnthropicEfforts = null;
        if (str != null) {
            String str2 = !StringsKt.isBlank(str) ? str : null;
            if (str2 != null) {
                Object obj = o.get("capabilities");
                JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
                JsonObject jsonObjectObj2 = jsonObject != null ? obj(jsonObject, "thinking") : null;
                List<String> listSupportedKeys = (jsonObjectObj2 == null || (jsonObjectObj = obj(jsonObjectObj2, "types")) == null) ? null : supportedKeys(jsonObjectObj);
                String str3 = str(o, "display_name");
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str3;
                JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("image_input") : null;
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                Boolean bool = jsonObject2 != null ? bool(jsonObject2, "supported") : null;
                Integer numM7747int = m7747int(o, "max_input_tokens");
                Boolean bool2 = jsonObjectObj2 != null ? bool(jsonObjectObj2, "supported") : null;
                if (listSupportedKeys != null) {
                    listAnthropicEfforts = anthropicEfforts(jsonObject != null ? obj(jsonObject, "effort") : null, listSupportedKeys);
                }
                return new ListedModel(str2, str4, null, bool, numM7747int, bool2, null, null, null, listAnthropicEfforts, listSupportedKeys, null, KnowledgeIndex.BODY_LIMIT, null);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    private final List<String> anthropicEfforts(JsonObject effort, List<String> types) {
        List<String> listEmptyList;
        if (effort == null) {
            listEmptyList = null;
        } else {
            if (!Intrinsics.areEqual((Object) bool(effort, "supported"), (Object) true)) {
                effort = null;
            }
            if (effort != null) {
                listEmptyList = supportedKeys(effort);
            } else {
                listEmptyList = null;
            }
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List listSortedWith = CollectionsKt.sortedWith(listEmptyList, new Comparator() { // from class: com.wangzan101.mika.core.model.ModelCatalog$anthropicEfforts$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Integer numValueOf = Integer.valueOf(ModelCatalog.EFFORT_ORDER.indexOf((String) t));
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                Integer numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : ModelCatalog.EFFORT_ORDER.size());
                Integer numValueOf3 = Integer.valueOf(ModelCatalog.EFFORT_ORDER.indexOf((String) t2));
                Integer num = numValueOf3.intValue() >= 0 ? numValueOf3 : null;
                return ComparisonsKt.compareValues(numValueOf2, Integer.valueOf(num != null ? num.intValue() : ModelCatalog.EFFORT_ORDER.size()));
            }
        });
        if (!types.contains("adaptive") || listSortedWith.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(types.contains(UiStates.DISABLED) ? ProviderStore.USE_NONE : null), (Iterable) listSortedWith);
    }

    private final List<String> supportedKeys(JsonObject jsonObject) {
        Set<String> setKeySet = jsonObject.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            Object obj2 = jsonObject.get(obj);
            JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            if (jsonObject2 != null ? Intrinsics.areEqual((Object) bool(jsonObject2, "supported"), (Object) true) : false) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final ListedModel geminiModel(JsonObject o) {
        String strRemovePrefix;
        ArrayList arrayList;
        String str = str(o, "name");
        if (str != null && (strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "models/")) != null) {
            String str2 = !StringsKt.isBlank(strRemovePrefix) ? strRemovePrefix : null;
            if (str2 != null) {
                Object obj = o.get("supportedGenerationMethods");
                JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (jsonArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (JsonElement jsonElement : jsonArray) {
                        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                        if (contentOrNull != null) {
                            arrayList2.add(contentOrNull);
                        }
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                if (arrayList != null && !arrayList.contains("generateContent")) {
                    return null;
                }
                String str3 = str(o, "displayName");
                if (str3 == null) {
                    str3 = "";
                }
                return new ListedModel(str2, str3, null, null, m7747int(o, "inputTokenLimit"), bool(o, "thinking"), null, null, null, null, null, null, 4044, null);
            }
        }
        return null;
    }

    private final boolean isCloudflareWorkersAi(String baseUrl) {
        String string = StringsKt.trim((CharSequence) baseUrl).toString();
        return StringsKt.contains((CharSequence) string, (CharSequence) "/accounts/", true) && (StringsKt.contains((CharSequence) string, (CharSequence) "api.cloudflare.com", true) || StringsKt.contains((CharSequence) string, (CharSequence) "/ai", true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object cloudflareWorkersAi(String str, final String str2, final Map<String, String> map, Continuation<? super ModelListResult> continuation) {
        C13851 c13851;
        Object objM7746fetchgIAlus;
        if (continuation instanceof C13851) {
            c13851 = (C13851) continuation;
            if ((c13851.label & Integer.MIN_VALUE) != 0) {
                c13851.label -= Integer.MIN_VALUE;
            } else {
                c13851 = new C13851(continuation);
            }
        } else {
            c13851 = new C13851(continuation);
        }
        Object obj = c13851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13851.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trimEnd(StringsKt.removeSuffix(StringsKt.trimEnd(StringsKt.trim((CharSequence) str).toString(), IOUtils.DIR_SEPARATOR_UNIX), (CharSequence) "/v1"), IOUtils.DIR_SEPARATOR_UNIX) + "/models/search?task=Text%20Generation");
            if (httpUrl == null) {
                return badUrl();
            }
            Request requestBuildRequest = buildRequest(new Function0() { // from class: com.wangzan101.mika.core.model.ModelCatalog$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ModelCatalog.cloudflareWorkersAi$lambda$68$lambda$61(httpUrl, map, str2);
                }
            });
            if (requestBuildRequest == null) {
                return illegalKey();
            }
            c13851.L$0 = this;
            c13851.label = 1;
            objM7746fetchgIAlus = m7746fetchgIAlus(requestBuildRequest, c13851);
            if (objM7746fetchgIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ModelCatalog) c13851.L$0;
            ResultKt.throwOnFailure(obj);
            objM7746fetchgIAlus = ((Result) obj).getValue();
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM7746fetchgIAlus);
        if (thM9752exceptionOrNullimpl != null) {
            return this.asFailure(thM9752exceptionOrNullimpl);
        }
        Object obj2 = ((JsonObject) objM7746fetchgIAlus).get((Object) "result");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray == null) {
            return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            ListedModel listedModelCloudflareModel = jsonObject != null ? this.cloudflareModel(jsonObject) : null;
            if (listedModelCloudflareModel != null) {
                arrayList.add(listedModelCloudflareModel);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.core.model.ModelCatalog$cloudflareWorkersAi$lambda$68$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(Intrinsics.areEqual((Object) ((ListedModel) t2).getToolCalls(), (Object) true)), Boolean.valueOf(Intrinsics.areEqual((Object) ((ListedModel) t).getToolCalls(), (Object) true)));
            }
        };
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.model.ModelCatalog$cloudflareWorkersAi$lambda$68$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((ListedModel) t).getId(), ((ListedModel) t2).getId());
            }
        });
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : listSortedWith) {
            if (hashSet.add(((ListedModel) obj3).getId())) {
                arrayList2.add(obj3);
            }
        }
        return new ModelListResult.Ok(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request cloudflareWorkersAi$lambda$68$lambda$61(HttpUrl httpUrl, Map map, String str) throws ModelError.IllegalHeader {
        Request.Builder builderWithHeaders = ClientHeadersKt.withHeaders(new Request.Builder().url(httpUrl).get(), map);
        String str2 = str;
        if (str2 != null && str2.length() != 0) {
            ApiKeyTextKt.headerOrReject(builderWithHeaders, "Authorization", "Bearer " + str);
        }
        return builderWithHeaders.build();
    }

    private final ListedModel cloudflareModel(JsonObject o) {
        Map mapEmptyMap;
        JsonObject jsonObjectObj;
        String str;
        String str2 = str(o, "name");
        if (str2 == null) {
            str2 = str(o, "id");
        }
        ArrayList arrayList = null;
        if (str2 != null) {
            String str3 = !StringsKt.isBlank(str2) ? str2 : null;
            if (str3 != null) {
                Object obj = o.get("properties");
                JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (jsonArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (JsonElement jsonElement : jsonArray) {
                        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                        Pair pair = (jsonObject == null || (str = str(jsonObject, "property_id")) == null) ? null : TuplesKt.to(str, jsonObject.get("value"));
                        if (pair != null) {
                            arrayList2.add(pair);
                        }
                    }
                    mapEmptyMap = MapsKt.toMap(arrayList2);
                } else {
                    mapEmptyMap = null;
                }
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                if (mapEmptyMap.containsKey("planned_deprecation_date")) {
                    return null;
                }
                String strCloudflareModel$propStr = cloudflareModel$propStr(mapEmptyMap, "context_window");
                Integer intOrNull = strCloudflareModel$propStr != null ? StringsKt.toIntOrNull(strCloudflareModel$propStr) : null;
                Boolean boolCloudflareModel$propBool = cloudflareModel$propBool(mapEmptyMap, "function_calling");
                Boolean boolCloudflareModel$propBool2 = cloudflareModel$propBool(mapEmptyMap, "vision");
                Boolean boolCloudflareModel$propBool3 = cloudflareModel$propBool(mapEmptyMap, "reasoning");
                Object obj2 = mapEmptyMap.get("reasoning_effort");
                JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                if (jsonObject2 != null && (jsonObjectObj = obj(jsonObject2, "value")) != null) {
                    Object obj3 = jsonObjectObj.get("supported_efforts");
                    JsonArray jsonArray2 = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
                    if (jsonArray2 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (JsonElement jsonElement2 : jsonArray2) {
                            JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                            String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                            if (contentOrNull != null) {
                                arrayList3.add(contentOrNull);
                            }
                        }
                        arrayList = arrayList3;
                    }
                }
                return new ListedModel(str3, StringsKt.removePrefix(str3, (CharSequence) "@cf/"), boolCloudflareModel$propBool, boolCloudflareModel$propBool2, intOrNull, boolCloudflareModel$propBool3, null, null, true, arrayList, null, null, 3264, null);
            }
        }
        return null;
    }

    private static final String cloudflareModel$propStr(Map<String, ? extends JsonElement> map, String str) {
        JsonElement jsonElement = map.get(str);
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private static final Boolean cloudflareModel$propBool(Map<String, ? extends JsonElement> map, String str) {
        String strCloudflareModel$propStr = cloudflareModel$propStr(map, str);
        if (strCloudflareModel$propStr != null) {
            return StringsKt.toBooleanStrictOrNull(strCloudflareModel$propStr);
        }
        return null;
    }

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelCatalog$Failure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "result", "Lcom/wangzan101/mika/core/model/ModelListResult$Failed;", "<init>", "(Lcom/wangzan101/mika/core/model/ModelListResult$Failed;)V", "getResult", "()Lcom/wangzan101/mika/core/model/ModelListResult$Failed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Failure extends Exception {
        private final ModelListResult.Failed result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(ModelListResult.Failed result) {
            super(result.getMessage());
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public final ModelListResult.Failed getResult() {
            return this.result;
        }
    }

    private final ModelListResult.Failed asFailure(Throwable th) {
        ModelListResult.Failed result;
        Failure failure = th instanceof Failure ? (Failure) th : null;
        return (failure == null || (result = failure.getResult()) == null) ? new ModelListResult.Failed(ListFailure.Network, null, 2, null) : result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: fetch-gIAlu-s, reason: not valid java name */
    public final Object m7746fetchgIAlus(Request request, Continuation<? super Result<JsonObject>> continuation) {
        ModelCatalog$fetch$1 modelCatalog$fetch$1;
        JsonObject jsonObject;
        if (continuation instanceof ModelCatalog$fetch$1) {
            modelCatalog$fetch$1 = (ModelCatalog$fetch$1) continuation;
            if ((modelCatalog$fetch$1.label & Integer.MIN_VALUE) != 0) {
                modelCatalog$fetch$1.label -= Integer.MIN_VALUE;
            } else {
                modelCatalog$fetch$1 = new ModelCatalog$fetch$1(this, continuation);
            }
        } else {
            modelCatalog$fetch$1 = new ModelCatalog$fetch$1(this, continuation);
        }
        Object objExecute = modelCatalog$fetch$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = modelCatalog$fetch$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objExecute);
                HttpSupport httpSupport = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient = this.http;
                modelCatalog$fetch$1.label = 1;
                objExecute = httpSupport.execute(okHttpClient, request, modelCatalog$fetch$1);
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
                Result.Companion companion = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new Failure(failureFor(rawResponse.getStatus(), rawResponse.getBody()))));
            }
            try {
                jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(rawResponse.getBody()));
            } catch (Exception unused) {
                jsonObject = null;
            }
            if (jsonObject == null) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new Failure(new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null))));
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9749constructorimpl(jsonObject);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(new Failure(new ModelListResult.Failed(ListFailure.INSTANCE.of(e2), null, 2, null))));
        }
    }

    private final ModelListResult.Failed failureFor(int status, String body) {
        if (status == 401) {
            return new ModelListResult.Failed(ListFailure.Auth, null, 2, null);
        }
        if (status != 402) {
            String str = body;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "insufficient_quota", false, 2, (Object) null)) {
                if (status == 400 && (StringsKt.contains$default((CharSequence) str, (CharSequence) "API_KEY_INVALID", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "API key not valid", false, 2, (Object) null))) {
                    return new ModelListResult.Failed(ListFailure.Auth, null, 2, null);
                }
                if (status == 429) {
                    return new ModelListResult.Failed(ListFailure.RateLimited, null, 2, null);
                }
                if (status == 404 || status == 405 || status == 501) {
                    return new ModelListResult.Failed(ListFailure.NotSupported, null, 2, null);
                }
                if (500 <= status && status < 600) {
                    return new ModelListResult.Failed(ListFailure.Server, "HTTP " + status);
                }
                if (status == 403) {
                    return new ModelListResult.Failed(ListFailure.Auth, null, 2, null);
                }
                return new ModelListResult.Failed(ListFailure.BadResponse, "HTTP " + status);
            }
        }
        return new ModelListResult.Failed(ListFailure.Quota, null, 2, null);
    }

    private final ModelListResult.Failed badUrl() {
        return new ModelListResult.Failed(ListFailure.BadUrl, null, 2, null);
    }

    private final ModelListResult.Failed illegalKey() {
        return new ModelListResult.Failed(ListFailure.IllegalKey, null, 2, null);
    }

    private final Request buildRequest(Function0<Request> build) {
        try {
            return build.invoke();
        } catch (ModelError.IllegalHeader | IllegalArgumentException unused) {
            return null;
        }
    }

    private final HttpUrl endpoint(String baseUrl, String path) {
        return HttpUrl.INSTANCE.parse(StringsKt.trimEnd(StringsKt.trim((CharSequence) baseUrl).toString(), IOUtils.DIR_SEPARATOR_UNIX) + path);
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

    private final JsonObject obj(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        if (obj instanceof JsonObject) {
            return (JsonObject) obj;
        }
        return null;
    }

    private final Boolean bool(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getBooleanOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private final Integer m7747int(JsonObject jsonObject, String str) {
        Integer intOrNull;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null || intOrNull.intValue() <= 0) {
            return null;
        }
        return intOrNull;
    }

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelCatalog$Companion;", "", "<init>", "()V", "MAX_PAGES", "", "EFFORT_ORDER", "", "", "getEFFORT_ORDER", "()Ljava/util/List;", "CHAT_TYPES", "", "getCHAT_TYPES", "()Ljava/util/Set;", "NON_CHAT_TYPES", "getNON_CHAT_TYPES", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getEFFORT_ORDER() {
            return ModelCatalog.EFFORT_ORDER;
        }

        public final Set<String> getCHAT_TYPES() {
            return ModelCatalog.CHAT_TYPES;
        }

        public final Set<String> getNON_CHAT_TYPES() {
            return ModelCatalog.NON_CHAT_TYPES;
        }
    }
}
