package com.wangzan101.mika.core.model.decision;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelHttp;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.model.usage.ConversationMeter;
import com.wangzan101.mika.core.model.usage.RunUsageTally;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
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
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: SystemOneDecisionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ<\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0096@¢\u0006\u0002\u0010\u001bJ,\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00192\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0016H\u0002J\u0014\u0010$\u001a\u0004\u0018\u00010\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/SystemOneDecisionModel;", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "endpoint", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "onUsage", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/model/Usage;", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Lkotlin/jvm/functions/Function2;)V", ImagesContract.URL, "Lokhttp3/HttpUrl;", "key", "client", "choose", "Lcom/wangzan101/mika/core/model/decision/DecisionChoice;", "state", "Lkotlinx/serialization/json/JsonElement;", "instructions", "options", "", "applicability", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "choice", "root", "Lkotlinx/serialization/json/JsonObject;", "needsApplicability", "", "probability", "", "value", "string", "usage", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemOneDecisionModel implements DecisionModel {
    private static final Companion Companion = new Companion(null);
    private static final MediaType JSON = MediaType.INSTANCE.get("application/json; charset=utf-8");

    @Deprecated
    public static final int TIMEOUT_MS = 10000;
    private final OkHttpClient client;
    private final String key;
    private final String model;
    private final Function2<Usage, Integer, Unit> onUsage;
    private final HttpUrl url;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.decision.SystemOneDecisionModel$choose$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemOneDecisionModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.decision.SystemOneDecisionModel", f = "SystemOneDecisionModel.kt", i = {0, 0, 0, 0, 0}, l = {86}, m = "choose", n = {"options", "applicability", "context", "usage", "issued"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SystemOneDecisionModel.this.choose(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SystemOneDecisionModel(String endpoint, String apiKey, String model, OkHttpClient http, Function2<? super Usage, ? super Integer, Unit> onUsage) throws DecisionError.InvalidRequest {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(onUsage, "onUsage");
        this.model = model;
        this.onUsage = onUsage;
        HttpUrl httpUrlEndpointUrl$core = DecisionConfig.INSTANCE.endpointUrl$core(endpoint);
        if (httpUrlEndpointUrl$core == null) {
            throw new DecisionError.InvalidRequest();
        }
        this.url = httpUrlEndpointUrl$core;
        String string = StringsKt.trim((CharSequence) apiKey).toString();
        String str = string;
        if (str.length() != 0) {
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    if (StringsKt.isBlank(this.model)) {
                        break;
                    }
                    this.key = string;
                    OkHttpClient.Builder builderNewBuilder = http.newBuilder();
                    Integer numValueOf = Integer.valueOf(http.callTimeoutMillis());
                    int iIntValue = numValueOf.intValue();
                    numValueOf = (1 > iIntValue || iIntValue >= 10001) ? null : numValueOf;
                    this.client = builderNewBuilder.callTimeout(numValueOf != null ? numValueOf.intValue() : 10000L, TimeUnit.MILLISECONDS).retryOnConnectionFailure(false).followRedirects(false).followSslRedirects(false).build();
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

    public /* synthetic */ SystemOneDecisionModel(String str, String str2, String str3, OkHttpClient okHttpClient, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null) : okHttpClient, (i & 16) != 0 ? new Function2() { // from class: com.wangzan101.mika.core.model.decision.SystemOneDecisionModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SystemOneDecisionModel._init_$lambda$0((Usage) obj, ((Integer) obj2).intValue());
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Usage usage, int i) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0283  */
    /* JADX WARN: Code duplicated, block: B:150:0x0285  */
    /* JADX WARN: Code duplicated, block: B:153:0x0292  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a7 A[Catch: all -> 0x02b4, TryCatch #12 {all -> 0x02b4, blocks: (B:154:0x0299, B:156:0x02a7, B:157:0x02b0), top: B:170:0x0299 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0150 A[Catch: all -> 0x0200, Exception -> 0x0205, Proxy -> 0x0209, QuotaExceeded -> 0x020e, Auth -> 0x0213, DecisionError -> 0x0218, CancellationException -> 0x021d, TryCatch #31 {Exception -> 0x0205, blocks: (B:54:0x0148, B:56:0x0150, B:57:0x0154, B:58:0x0157, B:61:0x016a, B:62:0x0173, B:59:0x015a, B:60:0x0162, B:69:0x0188, B:73:0x0193, B:92:0x01fa, B:93:0x01ff), top: B:179:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0157 A[Catch: all -> 0x0200, Exception -> 0x0205, Proxy -> 0x0209, QuotaExceeded -> 0x020e, Auth -> 0x0213, DecisionError -> 0x0218, CancellationException -> 0x021d, TryCatch #31 {Exception -> 0x0205, blocks: (B:54:0x0148, B:56:0x0150, B:57:0x0154, B:58:0x0157, B:61:0x016a, B:62:0x0173, B:59:0x015a, B:60:0x0162, B:69:0x0188, B:73:0x0193, B:92:0x01fa, B:93:0x01ff), top: B:179:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x015a A[Catch: all -> 0x0200, Exception -> 0x0205, Proxy -> 0x0209, QuotaExceeded -> 0x020e, Auth -> 0x0213, DecisionError -> 0x0218, CancellationException -> 0x021d, TryCatch #31 {Exception -> 0x0205, blocks: (B:54:0x0148, B:56:0x0150, B:57:0x0154, B:58:0x0157, B:61:0x016a, B:62:0x0173, B:59:0x015a, B:60:0x0162, B:69:0x0188, B:73:0x0193, B:92:0x01fa, B:93:0x01ff), top: B:179:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0162 A[Catch: all -> 0x0200, Exception -> 0x0205, Proxy -> 0x0209, QuotaExceeded -> 0x020e, Auth -> 0x0213, DecisionError -> 0x0218, CancellationException -> 0x021d, TryCatch #31 {Exception -> 0x0205, blocks: (B:54:0x0148, B:56:0x0150, B:57:0x0154, B:58:0x0157, B:61:0x016a, B:62:0x0173, B:59:0x015a, B:60:0x0162, B:69:0x0188, B:73:0x0193, B:92:0x01fa, B:93:0x01ff), top: B:179:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0182 A[Catch: Exception -> 0x0185, all -> 0x0200, Proxy -> 0x0209, QuotaExceeded -> 0x020e, Auth -> 0x0213, DecisionError -> 0x0218, CancellationException -> 0x021d, TRY_LEAVE, TryCatch #30 {Exception -> 0x0185, blocks: (B:63:0x0174, B:65:0x0182), top: B:177:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0185  */
    /* JADX WARN: Code duplicated, block: B:69:0x0188 A[Catch: all -> 0x0200, Exception -> 0x0205, Proxy -> 0x0209, QuotaExceeded -> 0x020e, Auth -> 0x0213, DecisionError -> 0x0218, CancellationException -> 0x021d, TRY_ENTER, TryCatch #31 {Exception -> 0x0205, blocks: (B:54:0x0148, B:56:0x0150, B:57:0x0154, B:58:0x0157, B:61:0x016a, B:62:0x0173, B:59:0x015a, B:60:0x0162, B:69:0x0188, B:73:0x0193, B:92:0x01fa, B:93:0x01ff), top: B:179:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0190  */
    /* JADX WARN: Code duplicated, block: B:72:0x0192  */
    /* JADX WARN: Code duplicated, block: B:75:0x0199  */
    /* JADX WARN: Code duplicated, block: B:76:0x019b  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c0 A[Catch: all -> 0x01cd, TryCatch #22 {all -> 0x01cd, blocks: (B:80:0x01af, B:82:0x01c0, B:83:0x01c9), top: B:172:0x01af }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01fa A[Catch: all -> 0x0200, Exception -> 0x0205, Proxy -> 0x0209, QuotaExceeded -> 0x020e, Auth -> 0x0213, DecisionError -> 0x0218, CancellationException -> 0x021d, TRY_ENTER, TryCatch #31 {Exception -> 0x0205, blocks: (B:54:0x0148, B:56:0x0150, B:57:0x0154, B:58:0x0157, B:61:0x016a, B:62:0x0173, B:59:0x015a, B:60:0x0162, B:69:0x0188, B:73:0x0193, B:92:0x01fa, B:93:0x01ff), top: B:179:0x0148 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.wangzan101.mika.core.model.decision.SystemOneDecisionModel] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, com.wangzan101.mika.core.model.Usage] */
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
    @Override // com.wangzan101.mika.core.model.decision.DecisionModel
    public Object choose(JsonElement jsonElement, String str, Map<String, String> map, String str2, Continuation<? super DecisionChoice> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        int i;
        RunUsageTally runUsageTally;
        ConversationMeter conversationMeter;
        CoroutineContext coroutineContext;
        Ref.ObjectRef objectRef;
        Object obj;
        ?? r4;
        ?? r3;
        ModelHttp.Reply reply;
        JsonObject jsonObject;
        boolean z;
        int i2;
        RunUsageTally runUsageTally2;
        ConversationMeter conversationMeter2;
        JsonElement toJsonElement;
        final ?? r2 = str;
        final ?? r5 = map;
        final ?? r6 = str2;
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
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        Unit unit = null;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = anonymousClass1.I$0;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) anonymousClass1.L$3;
                CoroutineContext coroutineContext2 = (CoroutineContext) anonymousClass1.L$2;
                String str3 = (String) anonymousClass1.L$1;
                Map map2 = (Map) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    objectRef = objectRef2;
                    r3 = map2;
                    obj = obj2;
                    coroutineContext = coroutineContext2;
                    r4 = str3;
                    r2 = i4;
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
                            if (r4 != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            DecisionChoice decisionChoiceChoice = choice(jsonObject, r3, z);
                            if (r2 != 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            runUsageTally2 = (RunUsageTally) coroutineContext.get(RunUsageTally.INSTANCE);
                            if (runUsageTally2 != null) {
                                runUsageTally2.add((Usage) objectRef.element, i2);
                            }
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                conversationMeter2 = (ConversationMeter) coroutineContext.get(ConversationMeter.INSTANCE);
                                if (conversationMeter2 != null) {
                                    conversationMeter2.record((Usage) objectRef.element, i2);
                                    unit = Unit.INSTANCE;
                                }
                                Result.m9749constructorimpl(unit);
                            } catch (Throwable th2) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th2));
                            }
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                this.onUsage.invoke(objectRef.element, Boxing.boxInt(i2));
                                Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th3));
                            }
                            return decisionChoiceChoice;
                        } catch (Exception unused2) {
                            throw new DecisionError.Network();
                        }
                    } catch (ModelError.Auth e) {
                        e = e;
                        throw e;
                    } catch (ModelError.Proxy e2) {
                        e = e2;
                        throw new ModelError.Proxy(e.getFailure(), null, 2, null);
                    } catch (ModelError.QuotaExceeded e3) {
                        e = e3;
                        throw e;
                    } catch (DecisionError e4) {
                        e = e4;
                        throw e;
                    } catch (CancellationException e5) {
                        e = e5;
                        throw e;
                    } catch (Throwable th4) {
                        th = th4;
                        r6 = coroutineContext;
                        r5 = objectRef;
                        th = th;
                        if (r2 != 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        runUsageTally = (RunUsageTally) r6.get(RunUsageTally.INSTANCE);
                        if (runUsageTally != null) {
                            runUsageTally.add((Usage) r5.element, i);
                        }
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            conversationMeter = (ConversationMeter) r6.get(ConversationMeter.INSTANCE);
                            if (conversationMeter != null) {
                                conversationMeter.record((Usage) r5.element, i);
                                unit = Unit.INSTANCE;
                            }
                            Result.m9749constructorimpl(unit);
                        } catch (Throwable th5) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th5));
                        }
                        try {
                            Result.Companion companion7 = Result.INSTANCE;
                            this.onUsage.invoke(r5.element, Boxing.boxInt(i));
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            throw th;
                        } catch (Throwable th6) {
                            Result.Companion companion8 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th6));
                            throw th;
                        }
                    }
                } catch (ModelError.Auth e6) {
                    e = e6;
                    throw e;
                } catch (ModelError.Proxy e7) {
                    e = e7;
                    throw new ModelError.Proxy(e.getFailure(), null, 2, null);
                } catch (ModelError.QuotaExceeded e8) {
                    e = e8;
                    throw e;
                } catch (DecisionError e9) {
                    e = e9;
                    throw e;
                } catch (CancellationException e10) {
                    e = e10;
                    throw e;
                } catch (Exception unused3) {
                    throw new DecisionError.Network();
                }
            }
            ResultKt.throwOnFailure(obj2);
            coroutineContext = anonymousClass1.get$context();
            objectRef = new Ref.ObjectRef();
            try {
                JobKt.ensureActive(coroutineContext);
                if (!StringsKt.isBlank((CharSequence) r2) && !map.isEmpty() && map.size() <= 255) {
                    if (!map.isEmpty()) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            if (StringsKt.isBlank(entry.getKey()) || StringsKt.isBlank(entry.getValue())) {
                            }
                        }
                    }
                    if (r6 == 0 || !StringsKt.isBlank((CharSequence) r6)) {
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, this.model);
                        jsonObjectBuilder.put("state", jsonElement);
                        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "questions", new Function1() { // from class: com.wangzan101.mika.core.model.decision.SystemOneDecisionModel$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return SystemOneDecisionModel.choose$lambda$10$lambda$9(r6, r2, r5, (JsonObjectBuilder) obj3);
                            }
                        });
                        Request requestBuild = new Request.Builder().url(this.url).header("Authorization", "Bearer " + this.key).header("Accept", "application/json").post(RequestBody.INSTANCE.create(jsonObjectBuilder.build().toString(), JSON)).build();
                        try {
                            ModelHttp modelHttp = ModelHttp.INSTANCE;
                            OkHttpClient okHttpClient = this.client;
                            anonymousClass1.L$0 = r5;
                            anonymousClass1.L$1 = r6;
                            anonymousClass1.L$2 = coroutineContext;
                            anonymousClass1.L$3 = objectRef;
                            anonymousClass1.I$0 = 1;
                            anonymousClass1.label = 1;
                            Object objSend = modelHttp.send(okHttpClient, requestBuild, anonymousClass1);
                            if (objSend == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = objSend;
                            r2 = 1;
                            r3 = r5;
                            r4 = r6;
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
                            if (r4 != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            DecisionChoice decisionChoiceChoice2 = choice(jsonObject, r3, z);
                            if (r2 != 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            runUsageTally2 = (RunUsageTally) coroutineContext.get(RunUsageTally.INSTANCE);
                            if (runUsageTally2 != null) {
                                runUsageTally2.add((Usage) objectRef.element, i2);
                            }
                            Result.Companion companion9 = Result.INSTANCE;
                            conversationMeter2 = (ConversationMeter) coroutineContext.get(ConversationMeter.INSTANCE);
                            if (conversationMeter2 != null) {
                                conversationMeter2.record((Usage) objectRef.element, i2);
                                unit = Unit.INSTANCE;
                            }
                            Result.m9749constructorimpl(unit);
                            Result.Companion companion10 = Result.INSTANCE;
                            this.onUsage.invoke(objectRef.element, Boxing.boxInt(i2));
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            return decisionChoiceChoice2;
                        } catch (ModelError.Auth e11) {
                            e = e11;
                            throw e;
                        } catch (ModelError.Proxy e12) {
                            e = e12;
                            throw new ModelError.Proxy(e.getFailure(), null, 2, null);
                        } catch (ModelError.QuotaExceeded e13) {
                            e = e13;
                            throw e;
                        } catch (DecisionError e14) {
                            e = e14;
                            throw e;
                        } catch (CancellationException e15) {
                            e = e15;
                            throw e;
                        } catch (Exception unused4) {
                            throw new DecisionError.Network();
                        } catch (Throwable th7) {
                            th = th7;
                            r6 = coroutineContext;
                            r5 = objectRef;
                            r2 = 1;
                            th = th;
                            if (r2 != 0) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            runUsageTally = (RunUsageTally) r6.get(RunUsageTally.INSTANCE);
                            if (runUsageTally != null) {
                                runUsageTally.add((Usage) r5.element, i);
                            }
                            Result.Companion companion11 = Result.INSTANCE;
                            conversationMeter = (ConversationMeter) r6.get(ConversationMeter.INSTANCE);
                            if (conversationMeter != null) {
                                conversationMeter.record((Usage) r5.element, i);
                                unit = Unit.INSTANCE;
                            }
                            Result.m9749constructorimpl(unit);
                            Result.Companion companion12 = Result.INSTANCE;
                            this.onUsage.invoke(r5.element, Boxing.boxInt(i));
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            throw th;
                        }
                    }
                }
                throw new DecisionError.InvalidRequest();
            } catch (ModelError.Auth e16) {
                e = e16;
            } catch (ModelError.Proxy e17) {
                e = e17;
            } catch (ModelError.QuotaExceeded e18) {
                e = e18;
            } catch (DecisionError e19) {
                e = e19;
            } catch (CancellationException e20) {
                e = e20;
            } catch (Exception unused5) {
            } catch (Throwable th8) {
                th = th8;
                r6 = coroutineContext;
                r5 = objectRef;
                r2 = 0;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit choose$lambda$10$lambda$9(final String str, final String str2, final Map map, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "choice", new Function1() { // from class: com.wangzan101.mika.core.model.decision.SystemOneDecisionModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SystemOneDecisionModel.choose$lambda$10$lambda$9$lambda$7(str2, map, (JsonObjectBuilder) obj);
            }
        });
        if (str != null) {
            JsonElementBuildersKt.putJsonObject(putJsonObject, "applicable", new Function1() { // from class: com.wangzan101.mika.core.model.decision.SystemOneDecisionModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SystemOneDecisionModel.choose$lambda$10$lambda$9$lambda$8(str, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit choose$lambda$10$lambda$9$lambda$7(String str, final Map map, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "choice");
        JsonElementBuildersKt.put(putJsonObject, "instructions", str);
        JsonElementBuildersKt.putJsonObject(putJsonObject, "criteria", new Function1() { // from class: com.wangzan101.mika.core.model.decision.SystemOneDecisionModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SystemOneDecisionModel.choose$lambda$10$lambda$9$lambda$7$lambda$6(map, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit choose$lambda$10$lambda$9$lambda$8(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "noul");
        JsonElementBuildersKt.put(putJsonObject, "instructions", str);
        return Unit.INSTANCE;
    }

    private final DecisionChoice choice(JsonObject root, Map<String, String> options, boolean needsApplicability) throws DecisionError.InvalidResponse {
        Object obj = root.get("answers");
        Double dValueOf = null;
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            throw new DecisionError.InvalidResponse();
        }
        Object obj2 = jsonObject.get((Object) "choice");
        JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
        if (jsonObject2 != null) {
            if (!Intrinsics.areEqual(string((JsonElement) jsonObject2.get((Object) "type")), "choice")) {
                throw new DecisionError.InvalidResponse();
            }
            String strString = string((JsonElement) jsonObject2.get((Object) "choice"));
            if (strString != null) {
                if (!options.containsKey(strString)) {
                    strString = null;
                }
                if (strString != null) {
                    Object obj3 = jsonObject2.get((Object) "probabilities");
                    JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                    if (jsonObject3 == null) {
                        throw new DecisionError.InvalidResponse();
                    }
                    if (!Intrinsics.areEqual(jsonObject3.keySet(), options.keySet())) {
                        throw new DecisionError.InvalidResponse();
                    }
                    JsonObject jsonObject4 = jsonObject3;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject4.size()));
                    Iterator<T> it = jsonObject4.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        linkedHashMap.put(entry.getKey(), Double.valueOf(probability((JsonElement) entry.getValue())));
                    }
                    if (Math.abs(CollectionsKt.sumOfDouble(linkedHashMap.values()) - 1.0d) > 0.01d) {
                        throw new DecisionError.InvalidResponse();
                    }
                    double dDoubleValue = ((Number) MapsKt.getValue(linkedHashMap, strString)).doubleValue();
                    Collection collectionValues = linkedHashMap.values();
                    if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                        Iterator it2 = collectionValues.iterator();
                        while (it2.hasNext()) {
                            if (((Number) it2.next()).doubleValue() > 1.0E-9d + dDoubleValue) {
                                throw new DecisionError.InvalidResponse();
                            }
                        }
                    }
                    if (needsApplicability) {
                        Object obj4 = jsonObject.get((Object) "applicable");
                        JsonObject jsonObject5 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                        if (jsonObject5 == null) {
                            throw new DecisionError.InvalidResponse();
                        }
                        if (!Intrinsics.areEqual(string((JsonElement) jsonObject5.get((Object) "type")), "noul")) {
                            throw new DecisionError.InvalidResponse();
                        }
                        dValueOf = Double.valueOf(probability((JsonElement) jsonObject5.get((Object) "noul")));
                    }
                    return new DecisionChoice(strString, dDoubleValue, dValueOf);
                }
            }
            throw new DecisionError.InvalidResponse();
        }
        throw new DecisionError.InvalidResponse();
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
        Integer numUsage$count;
        Object obj = root.get("usage");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject != null && (numUsage$count = usage$count(jsonObject, "input_tokens")) != null) {
            int iIntValue = numUsage$count.intValue();
            Integer numUsage$count2 = usage$count(jsonObject, "output_tokens");
            if (numUsage$count2 != null) {
                return new Usage(iIntValue, numUsage$count2.intValue(), 0, 0, false, 28, null);
            }
        }
        return null;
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

    /* JADX INFO: compiled from: SystemOneDecisionModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/SystemOneDecisionModel$Companion;", "", "<init>", "()V", "TIMEOUT_MS", "", "JSON", "Lokhttp3/MediaType;", "getJSON", "()Lokhttp3/MediaType;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MediaType getJSON() {
            return SystemOneDecisionModel.JSON;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit choose$lambda$10$lambda$9$lambda$7$lambda$6(Map map, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry entry : map.entrySet()) {
            JsonElementBuildersKt.put(putJsonObject, (String) entry.getKey(), (String) entry.getValue());
        }
        return Unit.INSTANCE;
    }
}
