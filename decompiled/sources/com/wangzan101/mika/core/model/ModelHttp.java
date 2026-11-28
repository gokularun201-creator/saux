package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ModelHttp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u001cJ(\u0010!\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelHttp;", "", "<init>", "()V", "send", "Lcom/wangzan101/mika/core/model/ModelHttp$Reply;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "request", "Lokhttp3/Request;", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAiError", "Lcom/wangzan101/mika/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "", "retryAfter", "", "body", ProviderStore.USE_MODEL, "streamError", "root", "Lkotlinx/serialization/json/JsonObject;", "contextTooLong", "", "reasoningEffortRejected", "Lcom/wangzan101/mika/core/model/ModelError$ReasoningEffortRejected;", "saysContextTooLong", "text", "saysContextTooLong$core", "CONTEXT_TOO_LONG", "Lkotlin/text/Regex;", "json", "Lkotlinx/serialization/json/Json;", "geminiError", "Reply", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelHttp {
    public static final ModelHttp INSTANCE = new ModelHttp();
    private static final Regex CONTEXT_TOO_LONG = new Regex("(?:exceed|longer than|larger than|greater than|max)[^.\\n]{0,40}?(?:context[ _](?:length|size|limit|window)|model[ _]length)|context_length|maximum context|context length of only", RegexOption.IGNORE_CASE);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.ModelHttp$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ModelHttp.json$lambda$3((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.ModelHttp$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelHttp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.ModelHttp", f = "ModelHttp.kt", i = {}, l = {22}, m = "send", n = {}, s = {})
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
            return ModelHttp.this.send(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ModelHttp.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelHttp$Reply;", "", NotificationCompat.CATEGORY_STATUS, "", "retryAfter", "", "body", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getStatus", "()I", "getRetryAfter", "()Ljava/lang/String;", "getBody", "ok", "", "getOk", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Reply {
        private final String body;
        private final String retryAfter;
        private final int status;

        public Reply(int i, String str, String body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.status = i;
            this.retryAfter = str;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getRetryAfter() {
            return this.retryAfter;
        }

        public final int getStatus() {
            return this.status;
        }

        public final boolean getOk() {
            int i = this.status;
            return 200 <= i && i < 300;
        }
    }

    private ModelHttp() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object send(OkHttpClient okHttpClient, Request request, Continuation<? super Reply> continuation) {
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
            HttpSupport httpSupport = HttpSupport.INSTANCE;
            anonymousClass1.label = 1;
            objExecute = httpSupport.execute(okHttpClient, request, anonymousClass1);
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
        return new Reply(rawResponse.getStatus(), rawResponse.getRetryAfter(), rawResponse.getBody());
    }

    public final ModelError openAiError(int status, String retryAfter, String body, String model) {
        ModelError badResponse;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(model, "model");
        ModelError modelErrorOf = ModelAccessErrors.INSTANCE.of(status, body, model);
        if (modelErrorOf != null) {
            return modelErrorOf;
        }
        ModelError.ReasoningEffortRejected reasoningEffortRejected = reasoningEffortRejected(status, body);
        if (reasoningEffortRejected != null) {
            return reasoningEffortRejected;
        }
        if (status == 401) {
            return new ModelError.Auth();
        }
        if (status == 402 || StringsKt.contains$default((CharSequence) body, (CharSequence) "insufficient_quota", false, 2, (Object) null)) {
            return new ModelError.QuotaExceeded();
        }
        if (status == 429) {
            return new ModelError.RateLimited(HttpSupport.INSTANCE.retryAfterMs(retryAfter, body));
        }
        if (contextTooLong(status, body)) {
            return new ModelError.ContextTooLong();
        }
        if (status == 404) {
            return new ModelError.ModelNotFound(model, ModelAccessErrors.INSTANCE.jsonDetail$core(body));
        }
        if (500 <= status && status < 600) {
            return new ModelError.Server(status, null, 2, null);
        }
        if (status == 403) {
            return new ModelError.Auth();
        }
        if (status >= 400) {
            badResponse = new ModelError.Server(status, ModelAccessErrors.INSTANCE.detail$core(body));
        } else {
            badResponse = new ModelError.BadResponse("HTTP " + status + StringUtils.SPACE + StringsKt.take(body, 200), null, 2, null);
        }
        return badResponse;
    }

    public final ModelError streamError(JsonObject root) {
        String contentOrNull;
        Intrinsics.checkNotNullParameter(root, "root");
        JsonElement jsonElement = (JsonElement) root.get("error");
        if (jsonElement == null) {
            return null;
        }
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "type") : null;
        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            Object obj = root.get("type");
            JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        }
        JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "message") : null;
        JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        String contentOrNull2 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
        if (Intrinsics.areEqual(contentOrNull, "rate_limit_error")) {
            return new ModelError.RateLimited(null);
        }
        if (Intrinsics.areEqual(contentOrNull, "overloaded_error")) {
            return new ModelError.Server(529, contentOrNull2);
        }
        return saysContextTooLong$core(jsonElement.toString()) ? new ModelError.ContextTooLong() : new ModelError.BadResponse(StringsKt.take(jsonElement.toString(), 200), null, 2, null);
    }

    public final boolean contextTooLong(int status, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return status == 400 && saysContextTooLong$core(body);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    public final ModelError.ReasoningEffortRejected reasoningEffortRejected(int status, String body) {
        Object objM9749constructorimpl;
        String contentOrNull;
        boolean z;
        Intrinsics.checkNotNullParameter(body, "body");
        if (status != 400) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ModelHttp modelHttp = this;
            JsonElement toJsonElement = json.parseToJsonElement(body);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "error") : null;
        JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        JsonElement jsonElement2 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "param") : null;
        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "param") : null;
            JsonPrimitive jsonPrimitive2 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
            contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        }
        String lowerCase = body.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean z2 = false;
        if (CollectionsKt.contains(SetsKt.setOf((Object[]) new String[]{"reasoning.effort", "reasoning_effort"}), contentOrNull)) {
            z = true;
        } else {
            if (contentOrNull == null) {
                String str = lowerCase;
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "reasoning.effort", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "reasoning_effort", false, 2, (Object) null)) {
                    z = true;
                }
            }
            z = false;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"invalid", "unsupported", "not supported", EnvironmentCompat.MEDIA_UNKNOWN});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it.next(), false, 2, (Object) null)) {
                    z2 = true;
                    break;
                }
            }
        }
        if (z && z2) {
            return new ModelError.ReasoningEffortRejected(ModelAccessErrors.INSTANCE.detail$core(body));
        }
        return null;
    }

    public final boolean saysContextTooLong$core(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return CONTEXT_TOO_LONG.containsMatchIn(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$3(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d1, code lost:
    
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) r2, (java.lang.CharSequence) "maximum", false, 2, (java.lang.Object) null) != false) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.wangzan101.mika.core.model.ModelError geminiError(int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.model.ModelHttp.geminiError(int, java.lang.String, java.lang.String, java.lang.String):com.wangzan101.mika.core.model.ModelError");
    }
}
