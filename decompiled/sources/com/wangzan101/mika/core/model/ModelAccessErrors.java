package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ModelAccessErrors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bJ \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0000¢\u0006\u0002\b\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u0016\u0010 \u001a\u0004\u0018\u00010\b*\u00020!2\u0006\u0010\"\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelAccessErrors;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "TOOLS_UNSUPPORTED", "", "", "NOT_AVAILABLE", "ENDPOINT_MISMATCH", "MODEL_RETIRED", "Lkotlin/text/Regex;", "QUOTA_ZERO", "NOT_FOUND", "of", "Lcom/wangzan101/mika/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "", "body", ProviderStore.USE_MODEL, "aboutTheModel", "", "lower", "detail", "detail$core", "jsonDetail", "jsonDetail$core", "clip", "text", "clip$core", "said", "str", "Lkotlinx/serialization/json/JsonObject;", "k", "DETAIL_MAX", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelAccessErrors {
    private static final int DETAIL_MAX = 160;
    public static final ModelAccessErrors INSTANCE = new ModelAccessErrors();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.ModelAccessErrors$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ModelAccessErrors.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final List<String> TOOLS_UNSUPPORTED = CollectionsKt.listOf((Object[]) new String[]{"does not support tools", "does not support tool", "doesn't support tools", "tools is not supported", "tools are not supported", "tool use is not supported", "tool calling is not supported", "function calling is not supported", "does not support function calling", "不支持工具", "不支持函数调用", "不支持 function call"});
    private static final List<String> NOT_AVAILABLE = CollectionsKt.listOf((Object[]) new String[]{"not activated", "not been activated", "model.accessdenied", "model access denied", "accessdenied.unpurchased", "not authorized to access this model", "not authorized to use this model", "not authorized to access the model", "do not have access to the model", "does not have access to the model", "does not have access to model", "do not have access to model", "no access to model", "no permission to access the model", "no permission to use the model", "model_not_available", "model is not available", "model not available", "not available for your account", "is not available on", "not available on", "not allowed to access", "require_workers_paid", "has been deprecated", "was deprecated", "未开通", "没有开通", "尚未开通", "无权限", "没有权限使用", "无权访问", "无权使用", "no longer available", "has been retired", "has been discontinued", "has been shut down", "已下线", "已停用", "已下架", "已停止服务"});
    private static final List<String> ENDPOINT_MISMATCH = CollectionsKt.listOf((Object[]) new String[]{"unsupported_model", "must be called via", "only supported in v1/", "not supported for this endpoint", "unsupported for this endpoint"});
    private static final Regex MODEL_RETIRED = new Regex("\\bmodels?\\b[^;,\\n]{0,80}?\\b(?:is|has been|was)\\s+(?:deprecated|retired)|\\bdeprecated\\s+models?\\b");
    private static final Regex QUOTA_ZERO = new Regex("\\blimit\\s*:\\s*0(?![\\d.])|\"quotavalue\"\\s*:\\s*\"?0\"?\\s*[,}]|(?:doesn't|does not|don't|do not) have (?:a |any )?free quota tier|has no free quota tier");
    private static final List<String> NOT_FOUND = CollectionsKt.listOf((Object[]) new String[]{"model_not_found", "model not found", "model does not exist", "model not exist", "no such model", "unknown model", "not found for api version", "模型不存在", "找不到模型"});

    private ModelAccessErrors() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:0: B:59:0x0115->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public final ModelError of(int status, String body, String model) {
        String str;
        List<String> list;
        Iterator<T> it;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(model, "model");
        String lowerCase = body.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (status == 429) {
            if (QUOTA_ZERO.containsMatchIn(lowerCase)) {
                return new ModelError.ModelNotAvailable(model, detail$core(body));
            }
            return null;
        }
        if (status != 400 && status != 403 && status != 404) {
            return null;
        }
        List<String> list2 = TOOLS_UNSUPPORTED;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it2.next(), false, 2, (Object) null)) {
                    return new ModelError.ToolsUnsupported(model);
                }
            }
        }
        List<String> list3 = ENDPOINT_MISMATCH;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it3.next(), false, 2, (Object) null)) {
                    if (!aboutTheModel(lowerCase, body, model)) {
                        break;
                    }
                    return new ModelError.ModelNotAvailable(model, detail$core(body));
                }
            }
        }
        List<String> list4 = NOT_AVAILABLE;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            str = lowerCase;
            if (!MODEL_RETIRED.containsMatchIn(str)) {
                if (status != 404) {
                    return null;
                }
                list = NOT_FOUND;
                if (!(list instanceof Collection)) {
                }
                it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                        return new ModelError.ModelNotFound(model, jsonDetail$core(body));
                    }
                }
                return null;
            }
        } else {
            Iterator<T> it4 = list4.iterator();
            while (it4.hasNext()) {
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it4.next(), false, 2, (Object) null)) {
                }
            }
            str = lowerCase;
            if (!MODEL_RETIRED.containsMatchIn(str)) {
                if (status != 404) {
                    return null;
                }
                list = NOT_FOUND;
                if (!(list instanceof Collection) && list.isEmpty()) {
                    return null;
                }
                it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                        return new ModelError.ModelNotFound(model, jsonDetail$core(body));
                    }
                }
                return null;
            }
        }
        return new ModelError.ModelNotAvailable(model, detail$core(body));
    }

    private final boolean aboutTheModel(String lower, String body, String model) {
        if (!StringsKt.contains$default((CharSequence) lower, (CharSequence) ProviderStore.USE_MODEL, false, 2, (Object) null)) {
            if (StringsKt.isBlank(model)) {
                return false;
            }
            String strSaid = said(body);
            if (strSaid != null) {
                body = strSaid;
            }
            String lowerCase = body.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = model.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final String detail$core(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        String strSaid = said(body);
        if (strSaid != null) {
            body = strSaid;
        }
        return clip$core(body);
    }

    public final String jsonDetail$core(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        String strSaid = said(body);
        String strClip$core = strSaid != null ? clip$core(strSaid) : null;
        return strClip$core == null ? "" : strClip$core;
    }

    public final String clip$core(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() <= 160) {
            return string;
        }
        return StringsKt.trimEnd((CharSequence) StringsKt.take(string, 160)).toString() + "…";
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    private final String said(String body) {
        Object objM9749constructorimpl;
        String str;
        String str2;
        try {
            Result.Companion companion = Result.INSTANCE;
            ModelAccessErrors modelAccessErrors = this;
            objM9749constructorimpl = Result.m9749constructorimpl(json.parseToJsonElement(body));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonElement jsonElement = (JsonElement) objM9749constructorimpl;
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject == null) {
            JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
            JsonElement jsonElement2 = jsonArray != null ? (JsonElement) CollectionsKt.firstOrNull((List) jsonArray) : null;
            jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
        }
        JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get("error") : null;
        JsonElement jsonElement4 = jsonObject != null ? (JsonElement) jsonObject.get("errors") : null;
        JsonArray jsonArray2 = jsonElement4 instanceof JsonArray ? (JsonArray) jsonElement4 : null;
        JsonElement jsonElement5 = jsonArray2 != null ? (JsonElement) CollectionsKt.firstOrNull((List) jsonArray2) : null;
        JsonObject jsonObject2 = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
        JsonObject jsonObject3 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
        if (jsonObject3 != null && (str2 = str(jsonObject3, "message")) != null) {
            return str2;
        }
        JsonPrimitive jsonPrimitive = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        if (jsonPrimitive == null) {
            str = null;
        } else {
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                str = JsonElementKt.getContentOrNull(jsonPrimitive);
            } else {
                str = null;
            }
        }
        if (str == null) {
            str = jsonObject2 != null ? str(jsonObject2, "message") : null;
            if (str == null) {
                str = jsonObject != null ? str(jsonObject, "message") : null;
                if (str == null) {
                    str = jsonObject != null ? str(jsonObject, NotificationCompat.CATEGORY_MESSAGE) : null;
                    if (str == null) {
                        if (jsonObject != null) {
                            return str(jsonObject, "detail");
                        }
                        return null;
                    }
                }
            }
        }
        return str;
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
}
