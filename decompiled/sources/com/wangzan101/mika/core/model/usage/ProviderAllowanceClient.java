package com.wangzan101.mika.core.model.usage;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.model.ApiKeyTextKt;
import com.wangzan101.mika.core.model.HttpSupport;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.RawResponse;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: ProviderAllowance.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J\f\u0010\u0013\u001a\u00020\u0010*\u00020\u0010H\u0002J\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u000b*\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\u0014\u0010\u0016\u001a\u00020\u0017*\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ProviderAllowanceClient;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", SearchIntents.EXTRA_QUERY, "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/model/usage/AllowanceSource;", VoiceVendors.F_API_KEY, "", "(Lcom/wangzan101/mika/core/model/usage/AllowanceSource;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deepSeek", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance$Balance;", "root", "Lkotlinx/serialization/json/JsonObject;", "openRouter", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance$KeyLimit;", McpCategory.DATA, "text", "name", "amount", "Ljava/math/BigDecimal;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderAllowanceClient {
    private final OkHttpClient http;

    /* JADX INFO: compiled from: ProviderAllowance.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AllowanceSource.values().length];
            try {
                iArr[AllowanceSource.DeepSeek.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AllowanceSource.Kimi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AllowanceSource.SiliconFlow.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AllowanceSource.OpenRouter.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.ProviderAllowanceClient$query$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderAllowance.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.usage.ProviderAllowanceClient", f = "ProviderAllowance.kt", i = {0}, l = {45}, m = SearchIntents.EXTRA_QUERY, n = {TaskService.EXTRA_SOURCE}, s = {"L$0"})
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
            return ProviderAllowanceClient.this.query(null, null, this);
        }
    }

    public ProviderAllowanceClient(OkHttpClient http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.http = http.newBuilder().followRedirects(false).followSslRedirects(false).callTimeout(10L, TimeUnit.SECONDS).build();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object query(AllowanceSource allowanceSource, String str, Continuation<? super ProviderAllowance> continuation) throws ModelError.Auth, ModelError.RateLimited, ModelError.Server, ModelError.BadResponse {
        AnonymousClass1 anonymousClass1;
        JsonObject jsonObject;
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
            if (allowanceSource == null || InternationalAllowanceSupport.resolve(allowanceSource.name()).status == InternationalAllowanceSupport.Status.CONSOLE_MANAGED) {
                return new ProviderAllowance.KeyLimit(null, null);
            }
            Request requestBuild = ApiKeyTextKt.headerOrReject(new Request.Builder().url(allowanceSource.getUrl()), "Authorization", "Bearer " + str).build();
            HttpSupport httpSupport = HttpSupport.INSTANCE;
            OkHttpClient okHttpClient = this.http;
            anonymousClass1.L$0 = allowanceSource;
            anonymousClass1.label = 1;
            objExecute = httpSupport.execute(okHttpClient, requestBuild, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            allowanceSource = (AllowanceSource) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        RawResponse rawResponse = (RawResponse) objExecute;
        int status = rawResponse.getStatus();
        if (status == 401 || status == 403) {
            throw new ModelError.Auth();
        }
        if (status == 429) {
            throw new ModelError.RateLimited(HttpSupport.retryAfterMs$default(HttpSupport.INSTANCE, rawResponse.getRetryAfter(), null, 2, null));
        }
        if (200 > status || status >= 300) {
            throw new ModelError.Server(rawResponse.getStatus(), null, 2, null);
        }
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(rawResponse.getBody());
            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (IllegalArgumentException unused) {
        }
        if (jsonObject == null) {
            throw new ModelError.BadResponse(null, null, 3, null);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[allowanceSource.ordinal()];
        if (i2 == 1) {
            return deepSeek(jsonObject);
        }
        if (i2 == 2) {
            if (!Intrinsics.areEqual(text(jsonObject, "code"), "0")) {
                throw new ModelError.BadResponse(null, null, 3, null);
            }
            return new ProviderAllowance.Balance(CollectionsKt.listOf(new AllowanceMoney(amount(data(jsonObject), "available_balance"), "CNY")));
        }
        if (i2 != 3) {
            if (i2 != 4) {
                InternationalAllowanceSupport.Result allowanceResult = InternationalAllowanceSupport.resolve(allowanceSource != null ? allowanceSource.name() : "");
                return new ProviderAllowance.KeyLimit(null, null);
            }
            return openRouter(data(jsonObject));
        }
        if (!Intrinsics.areEqual(text(jsonObject, NotificationCompat.CATEGORY_STATUS), "true") || !Intrinsics.areEqual(text(jsonObject, "code"), "20000")) {
            throw new ModelError.BadResponse(null, null, 3, null);
        }
        return new ProviderAllowance.Balance(CollectionsKt.listOf(new AllowanceMoney(amount(data(jsonObject), "totalBalance"), "CNY")));
    }

    private final ProviderAllowance.Balance deepSeek(JsonObject root) throws ModelError.BadResponse {
        Object obj = root.get("balance_infos");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            throw new ModelError.BadResponse(null, null, 3, null);
        }
        if (jsonArray.isEmpty()) {
            throw new ModelError.BadResponse(null, null, 3, null);
        }
        JsonArray jsonArray2 = jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
        for (JsonElement jsonElement : jsonArray2) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject == null) {
                throw new ModelError.BadResponse(null, null, 3, null);
            }
            String strText = text(jsonObject, "currency");
            if (strText != null) {
                if (!new Regex("[A-Z]{3}").matches(strText)) {
                    strText = null;
                }
                if (strText != null) {
                    arrayList.add(new AllowanceMoney(amount(jsonObject, "total_balance"), strText));
                }
            }
            throw new ModelError.BadResponse(null, null, 3, null);
        }
        return new ProviderAllowance.Balance(arrayList);
    }

    private final ProviderAllowance.KeyLimit openRouter(JsonObject data) {
        ResetPeriod resetPeriod = null;
        if (Intrinsics.areEqual(data.get("limit"), JsonNull.INSTANCE)) {
            return new ProviderAllowance.KeyLimit(null, null, 2, null);
        }
        AllowanceMoney allowanceMoney = new AllowanceMoney(amount(data, "limit_remaining"), "USD");
        String strText = text(data, "limit_reset");
        if (strText != null) {
            int iHashCode = strText.hashCode();
            if (iHashCode != -791707519) {
                if (iHashCode != 95346201) {
                    if (iHashCode == 1236635661 && strText.equals("monthly")) {
                        resetPeriod = ResetPeriod.Monthly;
                    }
                } else if (strText.equals("daily")) {
                    resetPeriod = ResetPeriod.Daily;
                }
            } else if (strText.equals("weekly")) {
                resetPeriod = ResetPeriod.Weekly;
            }
        }
        return new ProviderAllowance.KeyLimit(allowanceMoney, resetPeriod);
    }

    private final JsonObject data(JsonObject jsonObject) throws ModelError.BadResponse {
        Object obj = jsonObject.get(McpCategory.DATA);
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 != null) {
            return jsonObject2;
        }
        throw new ModelError.BadResponse(null, null, 3, null);
    }

    private final String text(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final BigDecimal amount(JsonObject jsonObject, String str) throws ModelError.BadResponse {
        BigDecimal bigDecimalOrNull;
        String strText = text(jsonObject, str);
        if (strText == null || (bigDecimalOrNull = StringsKt.toBigDecimalOrNull(strText)) == null) {
            throw new ModelError.BadResponse(null, null, 3, null);
        }
        return bigDecimalOrNull;
    }
}
