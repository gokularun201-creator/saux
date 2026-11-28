package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.core.calls.PhoneCallPortKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.usage.ModelHttpAttempts;
import com.wangzan101.mika.core.run.trace.TraceCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ResponsesModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 F2\u00020\u0001:\u0002EFBs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0!H\u0096@¢\u0006\u0002\u0010%JF\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0!2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020)0(H\u0096@¢\u0006\u0002\u0010*J;\u0010+\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0!2\b\b\u0002\u0010-\u001a\u00020\fH\u0000¢\u0006\u0002\b.JD\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0!2\u0006\u0010-\u001a\u00020\fH\u0082@¢\u0006\u0002\u00102J\u0010\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020$H\u0002J\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020,0!2\u0006\u00106\u001a\u00020\"H\u0002J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020,0!2\u0006\u00106\u001a\u00020\"H\u0002J\u0012\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020\u0003H\u0002J&\u0010;\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010\u00032\u0006\u0010>\u001a\u00020\u00032\b\u0010?\u001a\u0004\u0018\u00010\u0003H\u0002J,\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u00032\u0006\u0010+\u001a\u00020\u00032\b\u0010D\u001a\u0004\u0018\u000109H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/wangzan101/mika/core/model/ResponsesModel;", "Lcom/wangzan101/mika/core/model/StreamingChatModel;", "baseUrl", "", HelperHandoff.KEY_TOKEN, "Lcom/wangzan101/mika/core/model/BearerToken;", ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "chatGptPlan", "", "headers", "", "reasoningEffort", "accountLogin", "serviceTier", "Lcom/wangzan101/mika/core/model/OpenAiServiceTier;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/BearerToken;Ljava/lang/String;Lcom/wangzan101/mika/core/model/Capabilities;Lokhttp3/OkHttpClient;ZLjava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/OpenAiServiceTier;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "name", "getName", "()Ljava/lang/String;", "endpoint", "json", "Lkotlinx/serialization/json/Json;", "complete", "Lcom/wangzan101/mika/core/model/ModelReply;", "system", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "tools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "body", "Lkotlinx/serialization/json/JsonObject;", "includeReasoning", "body$core", "request", "Lokhttp3/Request;", "bearer", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toolJson", "t", "serialize", "m", "assistantItems", "errorBody", "Lcom/wangzan101/mika/core/model/ResponsesModel$ErrorBody;", "text", "errorOf", "Lcom/wangzan101/mika/core/model/ModelError;", "code", "message", "param", "httpError", NotificationCompat.CATEGORY_STATUS, "", "retryAfter", NotificationCompat.CATEGORY_ERROR, "ErrorBody", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponsesModel implements StreamingChatModel {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String ENCRYPTED_REASONING = "reasoning.encrypted_content";

    @Deprecated
    public static final String IMAGE_OMITTED = "[screenshot omitted: the current model cannot see images]";
    private final String accountLogin;
    private final Capabilities capabilities;
    private final boolean chatGptPlan;
    private final String endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final String model;
    private final String reasoningEffort;
    private final OpenAiServiceTier serviceTier;
    private final BearerToken token;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.ResponsesModel$completeStreaming$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.ResponsesModel", f = "ResponsesModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {84, DesktopProfile.WINDOW_CHROME_PX, DesktopProfile.WINDOW_CHROME_PX}, m = "completeStreaming", n = {"system", "messages", "tools", "onText", "stream", "includeReasoning", "fresh", "system", "messages", "tools", "onText", "stream", "includeReasoning", "fresh", "system", "messages", "tools", "onText", "stream", "includeReasoning", "fresh"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResponsesModel.this.completeStreaming(null, null, null, null, this);
        }
    }

    public ResponsesModel(String baseUrl, BearerToken token, String model, Capabilities capabilities, OkHttpClient http, boolean z, Map<String, String> headers, String str, String str2, OpenAiServiceTier openAiServiceTier) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.token = token;
        this.model = model;
        this.capabilities = capabilities;
        this.http = http;
        this.chatGptPlan = z;
        this.headers = headers;
        this.reasoningEffort = str;
        this.accountLogin = str2;
        this.serviceTier = openAiServiceTier;
        this.endpoint = StringsKt.trimEnd(StringsKt.trim((CharSequence) baseUrl).toString(), IOUtils.DIR_SEPARATOR_UNIX) + "/responses";
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    public Capabilities getCapabilities() {
        return this.capabilities;
    }

    public /* synthetic */ ResponsesModel(String str, BearerToken bearerToken, String str2, Capabilities capabilities, OkHttpClient okHttpClient, boolean z, Map map, String str3, String str4, OpenAiServiceTier openAiServiceTier, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bearerToken, str2, capabilities, okHttpClient, (i & 32) != 0 ? false : z, (i & 64) != 0 ? MapsKt.emptyMap() : map, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : openAiServiceTier);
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
    public static final Unit complete$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    public Object complete(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) {
        return completeStreaming(str, list, list2, new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesModel.complete$lambda$1((String) obj);
            }
        }, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:34:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x012d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0161  */
    /* JADX WARN: Code duplicated, block: B:42:0x017b  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0203  */
    /* JADX WARN: Code duplicated, block: B:71:0x0208  */
    /* JADX WARN: Code duplicated, block: B:74:0x0211  */
    /* JADX WARN: Code duplicated, block: B:77:0x0223  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0161 -> B:14:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.wangzan101.mika.core.model.StreamingChatModel
    public java.lang.Object completeStreaming(java.lang.String r25, java.util.List<com.wangzan101.mika.core.model.Message> r26, java.util.List<com.wangzan101.mika.core.model.ToolSpec> r27, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r28, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.model.ModelReply> r29) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.model.ResponsesModel.completeStreaming(java.lang.String, java.util.List, java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.ResponsesModel$completeStreaming$2, reason: invalid class name */
    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass2(Object obj) {
            super(1, obj, ResponsesStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((ResponsesStream) this.receiver).accept(p0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$3$lambda$2(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public static /* synthetic */ JsonObject body$core$default(ResponsesModel responsesModel, String str, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return responsesModel.body$core(str, list, list2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit body$lambda$11$lambda$6(List list, ResponsesModel responsesModel, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            putJsonArray.add(responsesModel.toolJson((ToolSpec) it.next()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit body$lambda$11$lambda$8$lambda$7(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "effort", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit body$lambda$11$lambda$10(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.add(putJsonArray, ENCRYPTED_REASONING);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    public final Object request(String str, String str2, List<Message> list, List<ToolSpec> list2, boolean z, Continuation<? super Request> continuation) throws ModelError.IllegalHeader {
        String str3;
        Request.Builder builderWithHeaders = ClientHeadersKt.withHeaders(new Request.Builder().url(this.endpoint), this.headers);
        String str4 = str;
        if (str4 != null && str4.length() != 0) {
            ApiKeyTextKt.headerOrReject(builderWithHeaders, "Authorization", "Bearer " + str);
        }
        Request.Builder builderHeader = builderWithHeaders.header("Accept", "text/event-stream");
        InferenceProtocol inferenceProtocol = InferenceProtocol.Responses;
        JsonObject jsonObjectBody$core = body$core(str2, list, list2, z);
        CoroutineContext context = continuation.getContext();
        if (context.get(TraceCall.INSTANCE) != null || context.get(ModelHttpAttempts.INSTANCE) != null) {
            if (this.chatGptPlan) {
                str3 = "openai";
            } else {
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(this.endpoint);
                if (Intrinsics.areEqual(httpUrl != null ? httpUrl.host() : null, "api.openai.com")) {
                    str3 = "openai";
                } else {
                    str3 = "openai_compatible";
                }
            }
            builderHeader.tag(InferenceRequest.class, new InferenceRequest(inferenceProtocol, jsonObjectBody$core, str3));
        }
        return builderHeader.post(RequestBody.INSTANCE.create(jsonObjectBody$core.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }

    private final List<JsonObject> serialize(Message m) {
        if (m.getRole() == Role.Assistant) {
            return assistantItems(m);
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
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "function_call_output");
            JsonElementBuildersKt.put(jsonObjectBuilder, PhoneCallPortKt.CALL_ID_FIELD, toolResult.getCallId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "output", toolResult.getContent());
            arrayList.add(jsonObjectBuilder.build());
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
            ArrayList arrayList5 = arrayList;
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "message");
            JsonElementBuildersKt.put(jsonObjectBuilder2, InterfacesKt.DESCRIBED_ROLE, m.getRole() == Role.System ? "developer" : "user");
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder2, "content", new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return ResponsesModel.serialize$lambda$21$lambda$20(arrayList4, this, (JsonArrayBuilder) obj3);
                }
            });
            arrayList5.add(jsonObjectBuilder2.build());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$21$lambda$20(List list, final ResponsesModel responsesModel, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Part part = (Part) it.next();
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.serialize$lambda$21$lambda$20$lambda$19$lambda$18(part, responsesModel, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$21$lambda$20$lambda$19$lambda$18(Part part, ResponsesModel responsesModel, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        if ((part instanceof Part.Image) && responsesModel.getCapabilities().getVision()) {
            JsonElementBuildersKt.put(addJsonObject, "type", "input_image");
            Part.Image image = (Part.Image) part;
            JsonElementBuildersKt.put(addJsonObject, "image_url", "data:" + image.getMime() + ";base64," + image.getPngBase64());
        } else {
            JsonElementBuildersKt.put(addJsonObject, "type", "input_text");
            JsonElementBuildersKt.put(addJsonObject, "text", part instanceof Part.Text ? ((Part.Text) part).getText() : IMAGE_OMITTED);
        }
        return Unit.INSTANCE;
    }

    private final List<JsonObject> assistantItems(Message m) {
        Object objM9749constructorimpl;
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (obj instanceof Part.ToolCall) {
                arrayList.add(obj);
            }
        }
        ArrayList<Part.ToolCall> arrayList2 = arrayList;
        ArrayList<String> arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String opaque = ((Part.ToolCall) it.next()).getOpaque();
            if (opaque != null) {
                arrayList3.add(opaque);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (String str : arrayList3) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ResponsesModel responsesModel = this;
                JsonElement toJsonElement = this.json.parseToJsonElement(str);
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            List listEmptyList = (List) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : listEmptyList) {
                if (obj2 instanceof JsonObject) {
                    arrayList5.add(obj2);
                }
            }
            CollectionsKt.addAll(arrayList4, arrayList5);
        }
        ArrayList arrayList6 = arrayList4;
        List<Part> parts2 = m.getParts();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : parts2) {
            if (obj3 instanceof Part.Text) {
                arrayList7.add(obj3);
            }
        }
        final String strJoinToString$default = CollectionsKt.joinToString$default(arrayList7, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return ResponsesModel.assistantItems$lambda$25((Part.Text) obj4);
            }
        }, 30, null);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.addAll(arrayList6);
        if (strJoinToString$default.length() > 0) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "message");
            JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, "assistant");
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "content", new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return ResponsesModel.assistantItems$lambda$31$lambda$28$lambda$27(strJoinToString$default, (JsonArrayBuilder) obj4);
                }
            });
            listCreateListBuilder.add(jsonObjectBuilder.build());
        }
        for (Part.ToolCall toolCall : arrayList2) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "function_call");
            JsonElementBuildersKt.put(jsonObjectBuilder2, PhoneCallPortKt.CALL_ID_FIELD, toolCall.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "name", toolCall.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "arguments", toolCall.getArgsJson());
            listCreateListBuilder.add(jsonObjectBuilder2.build());
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assistantItems$lambda$25(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantItems$lambda$31$lambda$28$lambda$27(final String str, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesModel.assistantItems$lambda$31$lambda$28$lambda$27$lambda$26(str, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantItems$lambda$31$lambda$28$lambda$27$lambda$26(String str, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "type", "output_text");
        JsonElementBuildersKt.put(addJsonObject, "text", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/model/ResponsesModel$ErrorBody;", "", "code", "", "message", "param", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getParam", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ErrorBody {
        private final String code;
        private final String message;
        private final String param;

        public static /* synthetic */ ErrorBody copy$default(ErrorBody errorBody, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBody.code;
            }
            if ((i & 2) != 0) {
                str2 = errorBody.message;
            }
            if ((i & 4) != 0) {
                str3 = errorBody.param;
            }
            return errorBody.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getParam() {
            return this.param;
        }

        public final ErrorBody copy(String code, String message, String param) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ErrorBody(code, message, param);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBody)) {
                return false;
            }
            ErrorBody errorBody = (ErrorBody) other;
            return Intrinsics.areEqual(this.code, errorBody.code) && Intrinsics.areEqual(this.message, errorBody.message) && Intrinsics.areEqual(this.param, errorBody.param);
        }

        public int hashCode() {
            String str = this.code;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode()) * 31;
            String str2 = this.param;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ErrorBody(code=" + this.code + ", message=" + this.message + ", param=" + this.param + ")";
        }

        public ErrorBody(String str, String message, String str2) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = str;
            this.message = message;
            this.param = str2;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getParam() {
            return this.param;
        }
    }

    private final ErrorBody errorBody(String text) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ResponsesModel responsesModel = this;
            JsonElement toJsonElement = this.json.parseToJsonElement(text);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
        if (jsonObject == null) {
            return null;
        }
        Object obj = jsonObject.get((Object) "error");
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 != null) {
            String str = ResponsesModelKt.str(jsonObject2, "code");
            if (str == null) {
                str = ResponsesModelKt.str(jsonObject2, "type");
            }
            String str2 = ResponsesModelKt.str(jsonObject2, "message");
            if (str2 == null) {
                str2 = "";
            }
            return new ErrorBody(str, str2, ResponsesModelKt.str(jsonObject2, "param"));
        }
        String str3 = ResponsesModelKt.str(jsonObject, "detail");
        if (str3 != null) {
            return new ErrorBody(null, str3, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ModelError errorOf(String code, String message, String param) {
        if (this.serviceTier != null && Intrinsics.areEqual(param, "service_tier")) {
            return new ModelError.ServiceTierRejected(ModelAccessErrors.INSTANCE.clip$core(message));
        }
        if (code == null) {
            return null;
        }
        switch (code.hashCode()) {
            case -2054838772:
                if (code.equals("server_error")) {
                    return new ModelError.Server(500, null, 2, null);
                }
                return null;
            case -1821691790:
                if (code.equals("subscription_sharing_user_not_eligible")) {
                    return new ModelError.ChatGptNotEligible(StringsKt.take(message, 200));
                }
                return null;
            case -1745575786:
                if (code.equals("rate_limit_exceeded")) {
                    return this.chatGptPlan ? new ModelError.ChatGptLimitReached() : new ModelError.RateLimited(null);
                }
                return null;
            case -1489253580:
                if (!code.equals("chatpass_v2_invalid_authorization_context")) {
                    return null;
                }
                return new ModelError.Auth();
            case -1173218820:
                if (code.equals("context_length_exceeded")) {
                    return new ModelError.ContextTooLong();
                }
                return null;
            case -1082931942:
                if (code.equals("subscription_sharing_usage_limit_exceeded")) {
                    return new ModelError.ChatGptLimitReached();
                }
                return null;
            case -1049092217:
                if (!code.equals("subscription_sharing_unsupported_capability")) {
                    return null;
                }
                if (param == null) {
                    param = "某项内容";
                }
                return new ModelError.BadResponse("服务端不支持请求里的 " + param, null, 2, null);
            case -733901113:
                if (code.equals("subscription_sharing_route_not_supported")) {
                    return new ModelError.BadResponse("服务端不支持这个接口", null, 2, null);
                }
                return null;
            case -114928703:
                if (!code.equals("subscription_sharing_user_unavailable")) {
                    return null;
                }
                return new ModelError.Server(503, null, 2, null);
            case 664665453:
                if (!code.equals("subscription_sharing_usage_unavailable")) {
                    return null;
                }
                return new ModelError.Server(503, null, 2, null);
            case 711956856:
                if (!code.equals("subscription_sharing_invalid_user")) {
                    return null;
                }
                return new ModelError.Auth();
            case 1038274944:
                if (code.equals("model_not_found")) {
                    return new ModelError.ModelNotFound(this.model, ModelAccessErrors.INSTANCE.clip$core(message));
                }
                return null;
            case 1708344031:
                if (!code.equals("chatpass_v2_scope_not_authorized")) {
                    return null;
                }
                return new ModelError.Auth();
            case 1715548988:
                if (code.equals("insufficient_quota")) {
                    return new ModelError.QuotaExceeded();
                }
                return null;
            default:
                return null;
        }
    }

    private final ModelError httpError(int status, String retryAfter, String body, ErrorBody err) {
        ModelError.AccountPlanNotAllowed accountPlanNotAllowedOf;
        ModelError auth;
        ModelError modelErrorErrorOf;
        if (err != null && (modelErrorErrorOf = errorOf(err.getCode(), err.getMessage(), err.getParam())) != null) {
            return modelErrorErrorOf;
        }
        if (status != 403 || this.accountLogin == null) {
            accountPlanNotAllowedOf = null;
        } else {
            String str = this.accountLogin;
            String message = err != null ? err.getMessage() : null;
            if (message == null) {
                message = "";
            }
            accountPlanNotAllowedOf = new ModelError.AccountPlanNotAllowed(str, StringsKt.take(message, 200));
        }
        if (accountPlanNotAllowedOf == null) {
            ModelError.ReasoningEffortRejected reasoningEffortRejected = ModelHttp.INSTANCE.reasoningEffortRejected(status, body);
            if (reasoningEffortRejected != null) {
                return reasoningEffortRejected;
            }
            accountPlanNotAllowedOf = ModelAccessErrors.INSTANCE.of(status, body, this.model);
            if (accountPlanNotAllowedOf == null) {
                if (status == 401) {
                    return new ModelError.Auth();
                }
                if (status == 403) {
                    if (this.chatGptPlan) {
                        String message2 = err != null ? err.getMessage() : null;
                        auth = new ModelError.ChatGptNotEligible(StringsKt.take(message2 != null ? message2 : "", 200));
                    } else {
                        auth = new ModelError.Auth();
                    }
                    return auth;
                }
                if (status == 429) {
                    return this.chatGptPlan ? new ModelError.ChatGptLimitReached() : new ModelError.RateLimited(HttpSupport.retryAfterMs$default(HttpSupport.INSTANCE, retryAfter, null, 2, null));
                }
                if (status == 402) {
                    return new ModelError.QuotaExceeded();
                }
                if (ModelHttp.INSTANCE.contextTooLong(status, body)) {
                    return new ModelError.ContextTooLong();
                }
                if (status == 404) {
                    return new ModelError.ModelNotFound(this.model, ModelAccessErrors.INSTANCE.jsonDetail$core(body));
                }
                if (500 <= status && status < 600) {
                    return new ModelError.Server(status, null, 2, null);
                }
                return status >= 400 ? new ModelError.Server(status, ModelAccessErrors.INSTANCE.detail$core(body)) : new ModelError.BadResponse("HTTP " + status + StringUtils.SPACE + StringsKt.take(body, 200), null, 2, null);
            }
        }
        return accountPlanNotAllowedOf;
    }

    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/model/ResponsesModel$Companion;", "", "<init>", "()V", "ENCRYPTED_REASONING", "", "IMAGE_OMITTED", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final JsonObject body$core(String system, List<Message> messages, final List<ToolSpec> tools, boolean includeReasoning) {
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(tools, "tools");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, this.model);
        if (system.length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "instructions", system);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, serialize((Message) it.next()));
        }
        jsonObjectBuilder.put("input", new JsonArray(arrayList));
        if (!tools.isEmpty()) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "tools", new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.body$lambda$11$lambda$6(tools, this, (JsonArrayBuilder) obj);
                }
            });
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "store", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "stream", (Boolean) true);
        final String str = this.reasoningEffort;
        if (str != null) {
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "reasoning", new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.body$lambda$11$lambda$8$lambda$7(str, (JsonObjectBuilder) obj);
                }
            });
        }
        OpenAiServiceTier openAiServiceTier = this.serviceTier;
        if (openAiServiceTier != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "service_tier", openAiServiceTier.getRequestValue());
        }
        if (includeReasoning) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "include", new Function1() { // from class: com.wangzan101.mika.core.model.ResponsesModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponsesModel.body$lambda$11$lambda$10((JsonArrayBuilder) obj);
                }
            });
        }
        return jsonObjectBuilder.build();
    }

    private final JsonObject toolJson(ToolSpec t) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "function");
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", t.getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", t.getDescription());
        try {
            jsonObjectBuilder.put("parameters", this.json.parseToJsonElement(t.getParametersJsonSchema()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "strict", (Boolean) false);
            return jsonObjectBuilder.build();
        } catch (Exception e) {
            throw new IllegalArgumentException("工具 " + t.getName() + " 的参数 schema 不是合法 JSON", e);
        }
    }
}
