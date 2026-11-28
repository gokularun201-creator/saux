package com.wangzan101.mika.core.model.decision;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelHttp;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.model.usage.RunUsageTally;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: GoogleDecisionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\t\u0018\u0000 92\u00020\u0001:\u00019BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ<\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0096@¢\u0006\u0002\u0010\u001cJ6\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u0010\u001f\u001a\u00020\u00172\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!0\u001aH\u0086@¢\u0006\u0002\u0010\"J>\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u0010\u001f\u001a\u00020\u00172\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!0\u001a2\u0006\u0010$\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010%J$\u0010&\u001a\u00020\f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!0\u001a2\u0006\u0010$\u001a\u00020\u000bH\u0002J$\u0010'\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020\u00172\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!0\u001aH\u0002J0\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u0010*\u001a\u00020(2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!0\u001aH\u0002J\u001c\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00170\u001a2\u0006\u0010,\u001a\u00020(H\u0002J>\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020.0\u001a2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00170\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u0003012\u0006\u00102\u001a\u00020\u0003H\u0002J\u0019\u00103\u001a\u0004\u0018\u00010.2\b\u00104\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u00105J\u0012\u00106\u001a\u00020.2\b\u00104\u001a\u0004\u0018\u00010\u0017H\u0002J\u0014\u00107\u001a\u0004\u0018\u00010\u00032\b\u00104\u001a\u0004\u0018\u00010\u0017H\u0002J\u0012\u00108\u001a\u0004\u0018\u00010\n2\u0006\u0010*\u001a\u00020(H\u0002R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/GoogleDecisionModel;", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "endpoint", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "onUsage", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/model/Usage;", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Lkotlin/jvm/functions/Function2;)V", ImagesContract.URL, "Lokhttp3/HttpUrl;", "modelName", "key", "client", "choose", "Lcom/wangzan101/mika/core/model/decision/DecisionChoice;", "state", "Lkotlinx/serialization/json/JsonElement;", "instructions", "options", "", "applicability", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluate", "Lcom/wangzan101/mika/core/model/decision/DecisionAnswer;", "input", "questions", "Lcom/wangzan101/mika/core/model/decision/DecisionQuestion;", "(Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "minCriteria", "(Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateQuestions", "buildPayload", "Lkotlinx/serialization/json/JsonObject;", "parseAnswers", "root", "scoreProbabilities", TaskService.EXTRA_ANSWER, "validateProbabilities", "", "raw", "expectedKeys", "", UiStates.SELECTED, "optionalProbability", "value", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Double;", "probability", "string", "usage", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleDecisionModel implements DecisionModel {
    private static final Companion Companion = new Companion(null);
    private static final MediaType JSON = MediaType.INSTANCE.get("application/json; charset=utf-8");

    @Deprecated
    public static final int MAX_OPTIONS = 255;

    @Deprecated
    public static final int MAX_QUESTIONS = 1000;

    @Deprecated
    public static final int MIN_SCORE_LEVELS = 2;

    @Deprecated
    public static final int TIMEOUT_MS = 10000;
    private final OkHttpClient client;
    private final String key;
    private final String model;
    private final String modelName;
    private final Function2<Usage, Integer, Unit> onUsage;
    private final HttpUrl url;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.decision.GoogleDecisionModel$choose$1, reason: invalid class name */
    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.decision.GoogleDecisionModel", f = "GoogleDecisionModel.kt", i = {0}, l = {106}, m = "choose", n = {"applicability"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleDecisionModel.this.choose(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.decision.GoogleDecisionModel$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.decision.GoogleDecisionModel", f = "GoogleDecisionModel.kt", i = {0, 0, 0, 0}, l = {137}, m = "execute", n = {"questions", "context", "usage", "issued"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C14021 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14021(Continuation<? super C14021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleDecisionModel.this.execute(null, null, 0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoogleDecisionModel(String endpoint, String apiKey, String model, OkHttpClient http, Function2<? super Usage, ? super Integer, Unit> onUsage) throws DecisionError.InvalidRequest {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(onUsage, "onUsage");
        this.model = model;
        this.onUsage = onUsage;
        HttpUrl httpUrlEndpointUrl$core = DecisionConfig.INSTANCE.endpointUrl$core(endpoint);
        if (httpUrlEndpointUrl$core != null) {
            Integer num = null;
            httpUrlEndpointUrl$core = (DecisionConfig.INSTANCE.isAiPlatformEndpoint(endpoint) || StringsKt.endsWith$default(httpUrlEndpointUrl$core.host(), "aiplatform.googleapis.com", false, 2, (Object) null)) ? null : httpUrlEndpointUrl$core;
            if (httpUrlEndpointUrl$core != null) {
                this.url = httpUrlEndpointUrl$core;
                this.modelName = StringsKt.trim((CharSequence) model).toString();
                String string = StringsKt.trim((CharSequence) apiKey).toString();
                String str = string;
                if (str.length() != 0) {
                    int i = 0;
                    while (true) {
                        if (i >= str.length()) {
                            if (this.modelName.length() == 0) {
                                break;
                            }
                            String str2 = this.modelName;
                            for (int i2 = 0; i2 < str2.length(); i2++) {
                                if (Character.isISOControl(str2.charAt(i2))) {
                                    break;
                                }
                            }
                            this.key = string;
                            OkHttpClient.Builder builderNewBuilder = http.newBuilder();
                            Integer numValueOf = Integer.valueOf(http.callTimeoutMillis());
                            int iIntValue = numValueOf.intValue();
                            if (1 <= iIntValue && iIntValue < 10001) {
                                num = numValueOf;
                            }
                            this.client = builderNewBuilder.callTimeout(num != null ? num.intValue() : 10000L, TimeUnit.MILLISECONDS).retryOnConnectionFailure(false).followRedirects(false).followSslRedirects(false).build();
                            return;
                        }
                        char cCharAt = str.charAt(i);
                        if (!('!' <= cCharAt && cCharAt < 127)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                throw new DecisionError.InvalidRequest();
            }
        }
        throw new DecisionError.InvalidRequest();
    }

    public /* synthetic */ GoogleDecisionModel(String str, String str2, String str3, OkHttpClient okHttpClient, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DecisionConfig.GOOGLE_ENDPOINT : str, str2, (i & 4) != 0 ? DecisionConfig.GOOGLE_MODEL : str3, (i & 8) != 0 ? NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null) : okHttpClient, (i & 16) != 0 ? new Function2() { // from class: com.wangzan101.mika.core.model.decision.GoogleDecisionModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return GoogleDecisionModel._init_$lambda$0((Usage) obj, ((Integer) obj2).intValue());
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Usage usage, int i) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.model.decision.DecisionModel
    public Object choose(JsonElement jsonElement, String str, Map<String, String> map, String str2, Continuation<? super DecisionChoice> continuation) throws Throwable {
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
            if (str2 != null && StringsKt.isBlank(str2)) {
                throw new DecisionError.InvalidRequest();
            }
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("choice", new DecisionQuestion.Choice(str, map));
            if (str2 != null) {
                mapCreateMapBuilder.put("applicable", new DecisionQuestion.Noul(str2));
            }
            Map<String, ? extends DecisionQuestion> mapBuild = MapsKt.build(mapCreateMapBuilder);
            anonymousClass1.L$0 = str2;
            anonymousClass1.label = 1;
            objExecute = execute(jsonElement, mapBuild, 1, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        Map map2 = (Map) objExecute;
        Object obj = map2.get("choice");
        Double dBoxDouble = null;
        DecisionAnswer.Choice choice = obj instanceof DecisionAnswer.Choice ? (DecisionAnswer.Choice) obj : null;
        if (choice == null) {
            throw new DecisionError.InvalidResponse();
        }
        if (str2 != null) {
            Object obj2 = map2.get("applicable");
            DecisionAnswer.Noul noul = obj2 instanceof DecisionAnswer.Noul ? (DecisionAnswer.Noul) obj2 : null;
            if (noul == null) {
                throw new DecisionError.InvalidResponse();
            }
            dBoxDouble = Boxing.boxDouble(noul.getNoul());
        }
        return new DecisionChoice(choice.getChoice(), ((Number) MapsKt.getValue(choice.getProbabilities(), choice.getChoice())).doubleValue(), dBoxDouble);
    }

    public final Object evaluate(JsonElement jsonElement, Map<String, ? extends DecisionQuestion> map, Continuation<? super Map<String, ? extends DecisionAnswer>> continuation) {
        return execute(jsonElement, map, 2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:123:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc A[Catch: all -> 0x013b, Exception -> 0x013f, Proxy -> 0x0142, QuotaExceeded -> 0x0146, Auth -> 0x014a, DecisionError -> 0x014e, CancellationException -> 0x0152, TryCatch #20 {Exception -> 0x013f, blocks: (B:34:0x00b4, B:36:0x00bc, B:37:0x00c0, B:38:0x00c3, B:41:0x00d6, B:42:0x00df, B:39:0x00c6, B:40:0x00ce, B:49:0x00f4, B:60:0x0135, B:61:0x013a), top: B:126:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: all -> 0x013b, Exception -> 0x013f, Proxy -> 0x0142, QuotaExceeded -> 0x0146, Auth -> 0x014a, DecisionError -> 0x014e, CancellationException -> 0x0152, TryCatch #20 {Exception -> 0x013f, blocks: (B:34:0x00b4, B:36:0x00bc, B:37:0x00c0, B:38:0x00c3, B:41:0x00d6, B:42:0x00df, B:39:0x00c6, B:40:0x00ce, B:49:0x00f4, B:60:0x0135, B:61:0x013a), top: B:126:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[Catch: all -> 0x013b, Exception -> 0x013f, Proxy -> 0x0142, QuotaExceeded -> 0x0146, Auth -> 0x014a, DecisionError -> 0x014e, CancellationException -> 0x0152, TryCatch #20 {Exception -> 0x013f, blocks: (B:34:0x00b4, B:36:0x00bc, B:37:0x00c0, B:38:0x00c3, B:41:0x00d6, B:42:0x00df, B:39:0x00c6, B:40:0x00ce, B:49:0x00f4, B:60:0x0135, B:61:0x013a), top: B:126:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce A[Catch: all -> 0x013b, Exception -> 0x013f, Proxy -> 0x0142, QuotaExceeded -> 0x0146, Auth -> 0x014a, DecisionError -> 0x014e, CancellationException -> 0x0152, TryCatch #20 {Exception -> 0x013f, blocks: (B:34:0x00b4, B:36:0x00bc, B:37:0x00c0, B:38:0x00c3, B:41:0x00d6, B:42:0x00df, B:39:0x00c6, B:40:0x00ce, B:49:0x00f4, B:60:0x0135, B:61:0x013a), top: B:126:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee A[Catch: Exception -> 0x00f1, all -> 0x013b, Proxy -> 0x0142, QuotaExceeded -> 0x0146, Auth -> 0x014a, DecisionError -> 0x014e, CancellationException -> 0x0152, TRY_LEAVE, TryCatch #6 {Exception -> 0x00f1, blocks: (B:43:0x00e0, B:45:0x00ee), top: B:123:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4 A[Catch: all -> 0x013b, Exception -> 0x013f, Proxy -> 0x0142, QuotaExceeded -> 0x0146, Auth -> 0x014a, DecisionError -> 0x014e, CancellationException -> 0x0152, TRY_ENTER, TRY_LEAVE, TryCatch #20 {Exception -> 0x013f, blocks: (B:34:0x00b4, B:36:0x00bc, B:37:0x00c0, B:38:0x00c3, B:41:0x00d6, B:42:0x00df, B:39:0x00c6, B:40:0x00ce, B:49:0x00f4, B:60:0x0135, B:61:0x013a), top: B:126:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135 A[Catch: all -> 0x013b, Exception -> 0x013f, Proxy -> 0x0142, QuotaExceeded -> 0x0146, Auth -> 0x014a, DecisionError -> 0x014e, CancellationException -> 0x0152, TRY_ENTER, TryCatch #20 {Exception -> 0x013f, blocks: (B:34:0x00b4, B:36:0x00bc, B:37:0x00c0, B:38:0x00c3, B:41:0x00d6, B:42:0x00df, B:39:0x00c6, B:40:0x00ce, B:49:0x00f4, B:60:0x0135, B:61:0x013a), top: B:126:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.wangzan101.mika.core.model.Usage] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.util.Map, java.util.Map<java.lang.String, ? extends com.wangzan101.mika.core.model.decision.DecisionQuestion>] */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r11v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v1, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.wangzan101.mika.core.model.decision.GoogleDecisionModel] */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlinx.serialization.json.JsonElement] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object execute(JsonElement jsonElement, Map<String, ? extends DecisionQuestion> map, int i, Continuation<? super Map<String, ? extends DecisionAnswer>> continuation) throws Throwable {
        C14021 c14021;
        int i2;
        RunUsageTally runUsageTally;
        Ref.ObjectRef objectRef;
        ModelError.Proxy e;
        ?? r10;
        ModelHttp.Reply reply;
        JsonObject jsonObject;
        RunUsageTally runUsageTally2;
        JsonElement toJsonElement;
        if (continuation instanceof C14021) {
            c14021 = (C14021) continuation;
            if ((c14021.label & Integer.MIN_VALUE) != 0) {
                c14021.label -= Integer.MIN_VALUE;
            } else {
                c14021 = new C14021(continuation);
            }
        } else {
            c14021 = new C14021(continuation);
        }
        Object obj = c14021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c14021.label;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = c14021.I$0;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) c14021.L$2;
                CoroutineContext coroutineContext = (CoroutineContext) c14021.L$1;
                Map map2 = (Map) c14021.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objectRef = objectRef2;
                    r10 = map2;
                    jsonElement = i4;
                    i = coroutineContext;
                    try {
                        try {
                            reply = (ModelHttp.Reply) obj;
                            if (!reply.getOk()) {
                                switch (reply.getStatus()) {
                                    case 401:
                                    case 403:
                                        throw new ModelError.Auth();
                                    case 402:
                                        throw new ModelError.QuotaExceeded();
                                    default:
                                        throw new DecisionError.Http(reply.getStatus());
                                }
                            }
                            try {
                                toJsonElement = Json.INSTANCE.parseToJsonElement(reply.getBody());
                                if (toJsonElement instanceof JsonObject) {
                                    jsonObject = (JsonObject) toJsonElement;
                                } else {
                                    jsonObject = null;
                                }
                            } catch (Exception unused) {
                            }
                            if (jsonObject != null) {
                                throw new DecisionError.InvalidResponse();
                            }
                            objectRef.element = usage(jsonObject);
                            Map<String, DecisionAnswer> answers = parseAnswers(jsonObject, r10);
                            i2 = jsonElement != 0 ? 1 : 0;
                            runUsageTally2 = (RunUsageTally) i.get(RunUsageTally.INSTANCE);
                            if (runUsageTally2 != null) {
                                runUsageTally2.add((Usage) objectRef.element, i2);
                            }
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                this.onUsage.invoke(objectRef.element, Boxing.boxInt(i2));
                                Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            return answers;
                        } catch (Exception unused2) {
                            throw new DecisionError.Network();
                        }
                    } catch (ModelError.Auth e2) {
                        throw e2;
                    } catch (ModelError.Proxy e3) {
                        e = e3;
                        throw new ModelError.Proxy(e.getFailure(), null, 2, null);
                    } catch (ModelError.QuotaExceeded e4) {
                        throw e4;
                    } catch (DecisionError e5) {
                        throw e5;
                    } catch (CancellationException e6) {
                        throw e6;
                    } catch (Throwable th2) {
                        th = th2;
                        map = objectRef;
                        i2 = jsonElement != 0 ? 1 : 0;
                        runUsageTally = (RunUsageTally) i.get(RunUsageTally.INSTANCE);
                        if (runUsageTally != null) {
                            runUsageTally.add((Usage) map.element, i2);
                        }
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            this.onUsage.invoke(map.element, Boxing.boxInt(i2));
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th3));
                        }
                        throw th;
                    }
                } catch (ModelError.Auth e7) {
                    throw e7;
                } catch (ModelError.Proxy e8) {
                    e = e8;
                    throw new ModelError.Proxy(e.getFailure(), null, 2, null);
                } catch (ModelError.QuotaExceeded e9) {
                    throw e9;
                } catch (DecisionError e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Exception unused3) {
                    throw new DecisionError.Network();
                }
            }
            ResultKt.throwOnFailure(obj);
            CoroutineContext coroutineContext2 = c14021.get$context();
            objectRef = new Ref.ObjectRef();
            try {
                JobKt.ensureActive(coroutineContext2);
                validateQuestions(map, i);
                Request requestBuild = new Request.Builder().url(this.url).header("x-goog-api-key", this.key).header("Accept", "application/json").post(RequestBody.INSTANCE.create(buildPayload(jsonElement, map).toString(), JSON)).build();
                try {
                    ModelHttp modelHttp = ModelHttp.INSTANCE;
                    OkHttpClient okHttpClient = this.client;
                    c14021.L$0 = map;
                    c14021.L$1 = coroutineContext2;
                    c14021.L$2 = objectRef;
                    c14021.I$0 = 1;
                    c14021.label = 1;
                    Object objSend = modelHttp.send(okHttpClient, requestBuild, c14021);
                    if (objSend == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = coroutineContext2;
                    obj = objSend;
                    jsonElement = 1;
                    r10 = map;
                    reply = (ModelHttp.Reply) obj;
                    if (!reply.getOk()) {
                        switch (reply.getStatus()) {
                            case 401:
                            case 403:
                                throw new ModelError.Auth();
                            case 402:
                                throw new ModelError.QuotaExceeded();
                            default:
                                throw new DecisionError.Http(reply.getStatus());
                        }
                    }
                    toJsonElement = Json.INSTANCE.parseToJsonElement(reply.getBody());
                    if (toJsonElement instanceof JsonObject) {
                        jsonObject = (JsonObject) toJsonElement;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        throw new DecisionError.InvalidResponse();
                    }
                    objectRef.element = usage(jsonObject);
                    Map<String, DecisionAnswer> answers2 = parseAnswers(jsonObject, r10);
                    if (jsonElement != 0) {
                    }
                    runUsageTally2 = (RunUsageTally) i.get(RunUsageTally.INSTANCE);
                    if (runUsageTally2 != null) {
                        runUsageTally2.add((Usage) objectRef.element, i2);
                    }
                    Result.Companion companion5 = Result.INSTANCE;
                    this.onUsage.invoke(objectRef.element, Boxing.boxInt(i2));
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    return answers2;
                } catch (ModelError.Auth e12) {
                    throw e12;
                } catch (ModelError.Proxy e13) {
                    e = e13;
                    throw new ModelError.Proxy(e.getFailure(), null, 2, null);
                } catch (ModelError.QuotaExceeded e14) {
                    throw e14;
                } catch (DecisionError e15) {
                    throw e15;
                } catch (CancellationException e16) {
                    throw e16;
                } catch (Exception unused4) {
                    throw new DecisionError.Network();
                } catch (Throwable th4) {
                    i = coroutineContext2;
                    map = objectRef;
                    th = th4;
                    jsonElement = 1;
                    if (jsonElement != 0) {
                    }
                    runUsageTally = (RunUsageTally) i.get(RunUsageTally.INSTANCE);
                    if (runUsageTally != null) {
                        runUsageTally.add((Usage) map.element, i2);
                    }
                    Result.Companion companion6 = Result.INSTANCE;
                    this.onUsage.invoke(map.element, Boxing.boxInt(i2));
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    throw th;
                }
            } catch (ModelError.Auth e17) {
                throw e17;
            } catch (ModelError.Proxy e18) {
                e = e18;
            } catch (ModelError.QuotaExceeded e19) {
                throw e19;
            } catch (DecisionError e20) {
                throw e20;
            } catch (CancellationException e21) {
                throw e21;
            } catch (Exception unused5) {
            } catch (Throwable th5) {
                i = coroutineContext2;
                map = objectRef;
                th = th5;
                jsonElement = 0;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x003e A[SYNTHETIC] */
    private final void validateQuestions(Map<String, ? extends DecisionQuestion> questions, int minCriteria) throws DecisionError.InvalidRequest {
        if (!questions.isEmpty() && questions.size() <= 1000) {
            if (!questions.isEmpty()) {
                Iterator<Map.Entry<String, ? extends DecisionQuestion>> it = questions.entrySet().iterator();
                while (it.hasNext()) {
                    if (!StringsKt.isBlank(it.next().getKey())) {
                    }
                }
            }
            for (DecisionQuestion decisionQuestion : questions.values()) {
                if (StringsKt.isBlank(decisionQuestion.getInstructions())) {
                    throw new DecisionError.InvalidRequest();
                }
                if (!(decisionQuestion instanceof DecisionQuestion.Noul)) {
                    if (decisionQuestion instanceof DecisionQuestion.Choice) {
                        DecisionQuestion.Choice choice = (DecisionQuestion.Choice) decisionQuestion;
                        int size = choice.getCriteria().size();
                        if (minCriteria <= size && size < 256) {
                            Map<String, String> criteria = choice.getCriteria();
                            if (criteria.isEmpty()) {
                                continue;
                            } else {
                                for (Map.Entry<String, String> entry : criteria.entrySet()) {
                                    if (StringsKt.isBlank(entry.getKey()) || StringsKt.isBlank(entry.getValue())) {
                                    }
                                }
                            }
                        }
                        throw new DecisionError.InvalidRequest();
                    }
                    if (!(decisionQuestion instanceof DecisionQuestion.Score)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DecisionQuestion.Score score = (DecisionQuestion.Score) decisionQuestion;
                    int size2 = score.getLevels().size();
                    if (2 <= size2 && size2 < 256) {
                        List<String> levels = score.getLevels();
                        if ((levels instanceof Collection) && levels.isEmpty()) {
                            if (CollectionsKt.distinct(score.getLevels()).size() == score.getLevels().size()) {
                            }
                        } else {
                            Iterator<T> it2 = levels.iterator();
                            while (it2.hasNext()) {
                                if (!StringsKt.isBlank((String) it2.next())) {
                                }
                            }
                            if (CollectionsKt.distinct(score.getLevels()).size() == score.getLevels().size()) {
                            }
                        }
                    }
                    throw new DecisionError.InvalidRequest();
                }
            }
            return;
        }
        throw new DecisionError.InvalidRequest();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    private final JsonObject buildPayload(JsonElement input, final Map<String, ? extends DecisionQuestion> questions) {
        String string;
        if (input instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) input;
            if (jsonPrimitive.getIsString()) {
                string = jsonPrimitive.getContent();
            } else {
                string = input.toString();
            }
        } else {
            string = input.toString();
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, this.modelName);
        JsonElementBuildersKt.put(jsonObjectBuilder, "input", string);
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "questions", new Function1() { // from class: com.wangzan101.mika.core.model.decision.GoogleDecisionModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoogleDecisionModel.buildPayload$lambda$19$lambda$18(questions, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildPayload$lambda$19$lambda$18$lambda$17$lambda$16(final DecisionQuestion decisionQuestion, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        if (decisionQuestion instanceof DecisionQuestion.Noul) {
            JsonElementBuildersKt.put(putJsonObject, "type", "noul");
            JsonElementBuildersKt.put(putJsonObject, "instructions", ((DecisionQuestion.Noul) decisionQuestion).getInstructions());
        } else if (decisionQuestion instanceof DecisionQuestion.Choice) {
            JsonElementBuildersKt.put(putJsonObject, "type", "choice");
            JsonElementBuildersKt.put(putJsonObject, "instructions", ((DecisionQuestion.Choice) decisionQuestion).getInstructions());
            JsonElementBuildersKt.putJsonObject(putJsonObject, "criteria", new Function1() { // from class: com.wangzan101.mika.core.model.decision.GoogleDecisionModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GoogleDecisionModel.buildPayload$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(decisionQuestion, (JsonObjectBuilder) obj);
                }
            });
        } else {
            if (!(decisionQuestion instanceof DecisionQuestion.Score)) {
                throw new NoWhenBranchMatchedException();
            }
            JsonElementBuildersKt.put(putJsonObject, "type", "score");
            JsonElementBuildersKt.put(putJsonObject, "instructions", ((DecisionQuestion.Score) decisionQuestion).getInstructions());
            JsonElementBuildersKt.putJsonArray(putJsonObject, "levels", new Function1() { // from class: com.wangzan101.mika.core.model.decision.GoogleDecisionModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GoogleDecisionModel.buildPayload$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(decisionQuestion, (JsonArrayBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildPayload$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(DecisionQuestion decisionQuestion, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry<String, String> entry : ((DecisionQuestion.Choice) decisionQuestion).getCriteria().entrySet()) {
            JsonElementBuildersKt.put(putJsonObject, entry.getKey(), entry.getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildPayload$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(DecisionQuestion decisionQuestion, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (String str : ((DecisionQuestion.Score) decisionQuestion).getLevels()) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "label", str);
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    private final Map<String, DecisionAnswer> parseAnswers(JsonObject root, Map<String, ? extends DecisionQuestion> questions) throws DecisionError.InvalidResponse {
        DecisionAnswer score;
        Object obj = root.get("answers");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            throw new DecisionError.InvalidResponse();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(questions.size());
        for (Map.Entry<String, ? extends DecisionQuestion> entry : questions.entrySet()) {
            String key = entry.getKey();
            DecisionQuestion value = entry.getValue();
            Object obj2 = jsonObject.get((Object) key);
            JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            if (jsonObject2 == null) {
                throw new DecisionError.InvalidResponse();
            }
            Double dOptionalProbability = optionalProbability((JsonElement) jsonObject2.get("confidence"));
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            if (value instanceof DecisionQuestion.Noul) {
                if (!Intrinsics.areEqual(string((JsonElement) jsonObject2.get("type")), "noul")) {
                    throw new DecisionError.InvalidResponse();
                }
                score = new DecisionAnswer.Noul(probability((JsonElement) jsonObject2.get("noul")), dOptionalProbability);
            } else {
                if (value instanceof DecisionQuestion.Choice) {
                    if (!Intrinsics.areEqual(string((JsonElement) jsonObject2.get("type")), "choice")) {
                        throw new DecisionError.InvalidResponse();
                    }
                    String strString = string((JsonElement) jsonObject2.get("choice"));
                    if (strString != null) {
                        DecisionQuestion.Choice choice = (DecisionQuestion.Choice) value;
                        if (!choice.getCriteria().containsKey(strString)) {
                            strString = null;
                        }
                        if (strString != null) {
                            Object obj3 = jsonObject2.get("probabilities");
                            JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                            if (jsonObject3 == null) {
                                Object obj4 = jsonObject2.get("criteria");
                                jsonObject3 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                                if (jsonObject3 == null) {
                                    throw new DecisionError.InvalidResponse();
                                }
                            }
                            score = new DecisionAnswer.Choice(strString, validateProbabilities(jsonObject3, choice.getCriteria().keySet(), strString), dOptionalProbability);
                        }
                    }
                    throw new DecisionError.InvalidResponse();
                }
                if (!(value instanceof DecisionQuestion.Score)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!Intrinsics.areEqual(string((JsonElement) jsonObject2.get("type")), "score")) {
                    throw new DecisionError.InvalidResponse();
                }
                String strString2 = string((JsonElement) jsonObject2.get("score"));
                if (strString2 != null) {
                    DecisionQuestion.Score score2 = (DecisionQuestion.Score) value;
                    if (!score2.getLevels().contains(strString2)) {
                        strString2 = null;
                    }
                    if (strString2 != null) {
                        score = new DecisionAnswer.Score(strString2, validateProbabilities(scoreProbabilities(jsonObject2), CollectionsKt.toSet(score2.getLevels()), strString2), dOptionalProbability);
                    }
                }
                throw new DecisionError.InvalidResponse();
            }
            linkedHashMap2.put(key, score);
        }
        return linkedHashMap;
    }

    private final Map<String, JsonElement> scoreProbabilities(JsonObject answer) throws DecisionError.InvalidResponse {
        Object obj = answer.get("probabilities");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject != null) {
            return jsonObject;
        }
        Object obj2 = answer.get("criteria");
        JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
        if (jsonObject2 != null) {
            return jsonObject2;
        }
        Object obj3 = (JsonElement) answer.get("levels");
        if (obj3 instanceof JsonObject) {
            return (Map) obj3;
        }
        if (obj3 instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) obj3;
            LinkedHashMap linkedHashMap = new LinkedHashMap(jsonArray.size());
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject3 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject3 == null) {
                    throw new DecisionError.InvalidResponse();
                }
                String strString = string((JsonElement) jsonObject3.get((Object) "label"));
                if (strString == null) {
                    throw new DecisionError.InvalidResponse();
                }
                JsonElement jsonElement2 = (JsonElement) jsonObject3.get((Object) "probability");
                if (jsonElement2 == null) {
                    throw new DecisionError.InvalidResponse();
                }
                if (linkedHashMap.put(strString, jsonElement2) != null) {
                    throw new DecisionError.InvalidResponse();
                }
            }
            return linkedHashMap;
        }
        throw new DecisionError.InvalidResponse();
    }

    private final Map<String, Double> validateProbabilities(Map<String, ? extends JsonElement> raw, Set<String> expectedKeys, String selected) throws DecisionError.InvalidResponse {
        if (!Intrinsics.areEqual(raw.keySet(), expectedKeys)) {
            throw new DecisionError.InvalidResponse();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(raw.size()));
        Iterator<T> it = raw.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), Double.valueOf(probability((JsonElement) entry.getValue())));
        }
        if (Math.abs(CollectionsKt.sumOfDouble(linkedHashMap.values()) - 1.0d) > 0.01d) {
            throw new DecisionError.InvalidResponse();
        }
        double dDoubleValue = ((Number) MapsKt.getValue(linkedHashMap, selected)).doubleValue();
        Collection collectionValues = linkedHashMap.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                if (((Number) it2.next()).doubleValue() > 1.0E-9d + dDoubleValue) {
                    throw new DecisionError.InvalidResponse();
                }
            }
        }
        return linkedHashMap;
    }

    private final Double optionalProbability(JsonElement value) {
        if (value == null || (value instanceof JsonNull)) {
            return null;
        }
        return Double.valueOf(probability(value));
    }

    private final double probability(JsonElement value) throws DecisionError.InvalidResponse {
        Double doubleOrNull;
        Double d = null;
        JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
        if (jsonPrimitive == null) {
            throw new DecisionError.InvalidResponse();
        }
        if (jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null && (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE && 0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                d = doubleOrNull;
            }
            if (d != null) {
                return d.doubleValue();
            }
        }
        throw new DecisionError.InvalidResponse();
    }

    private final String string(JsonElement value) {
        JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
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

    private final Usage usage(JsonObject root) {
        int iIntValue;
        Object obj = root.get("usage");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            return null;
        }
        Integer numUsage$count = usage$count(jsonObject, "total_input_tokens");
        if (numUsage$count == null && (numUsage$count = usage$count(jsonObject, "input_tokens")) == null) {
            return null;
        }
        int iIntValue2 = numUsage$count.intValue();
        Integer numUsage$count2 = usage$count(jsonObject, "total_output_tokens");
        if (numUsage$count2 != null) {
            iIntValue = numUsage$count2.intValue();
        } else {
            Integer numUsage$count3 = usage$count(jsonObject, "output_tokens");
            iIntValue = numUsage$count3 != null ? numUsage$count3.intValue() : 0;
        }
        return new Usage(iIntValue2, iIntValue, 0, 0, false, 28, null);
    }

    private static final Integer usage$count(JsonObject jsonObject, String str) {
        Integer intOrNull;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null || intOrNull.intValue() < 0) {
            return null;
        }
        return intOrNull;
    }

    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/GoogleDecisionModel$Companion;", "", "<init>", "()V", "TIMEOUT_MS", "", "MAX_QUESTIONS", "MIN_SCORE_LEVELS", "MAX_OPTIONS", "JSON", "Lokhttp3/MediaType;", "getJSON", "()Lokhttp3/MediaType;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MediaType getJSON() {
            return GoogleDecisionModel.JSON;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildPayload$lambda$19$lambda$18(Map map, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            final DecisionQuestion decisionQuestion = (DecisionQuestion) entry.getValue();
            JsonElementBuildersKt.putJsonObject(putJsonObject, str, new Function1() { // from class: com.wangzan101.mika.core.model.decision.GoogleDecisionModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GoogleDecisionModel.buildPayload$lambda$19$lambda$18$lambda$17$lambda$16(decisionQuestion, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }
}
