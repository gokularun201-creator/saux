package com.wangzan101.mika.core.calls;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneCallTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0000\u001a,\u0010\u0016\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"GOAL_LIMIT", "", "QUESTION_COUNT_LIMIT", "QUESTION_LIMIT", "CONTEXT_LIMIT", "CONSTRAINT_LIMIT", "CALL_TASK_FIELD", "", "fields", "", "phoneCallTaskSchema", "Lkotlinx/serialization/json/JsonObject;", "getPhoneCallTaskSchema", "()Lkotlinx/serialization/json/JsonObject;", "textSchema", "description", "max", "min", "parsePhoneCallTask", "Lcom/wangzan101/mika/core/calls/PhoneCallTask;", "value", "Lkotlinx/serialization/json/JsonElement;", "parseText", "field", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneCallTaskKt {
    public static final String CALL_TASK_FIELD = "task";
    private static final int CONSTRAINT_LIMIT = 600;
    private static final int CONTEXT_LIMIT = 1000;
    private static final int GOAL_LIMIT = 400;
    private static final int QUESTION_COUNT_LIMIT = 8;
    private static final int QUESTION_LIMIT = 200;
    private static final Set<String> fields = SetsKt.setOf((Object[]) new String[]{TaskService.EXTRA_GOAL, "questions", "context", "constraints"});
    private static final JsonObject phoneCallTaskSchema;

    static {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "object");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "The user's instructions for this call only. Include task whenever the user provided an objective. Do not invent instructions.");
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "properties", new Function1() { // from class: com.wangzan101.mika.core.calls.PhoneCallTaskKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneCallTaskKt.phoneCallTaskSchema$lambda$3$lambda$1((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "required", new Function1() { // from class: com.wangzan101.mika.core.calls.PhoneCallTaskKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneCallTaskKt.phoneCallTaskSchema$lambda$3$lambda$2((JsonArrayBuilder) obj);
            }
        });
        JsonElementBuildersKt.put(jsonObjectBuilder, "additionalProperties", (Boolean) false);
        phoneCallTaskSchema = jsonObjectBuilder.build();
    }

    public static final JsonObject getPhoneCallTaskSchema() {
        return phoneCallTaskSchema;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit phoneCallTaskSchema$lambda$3$lambda$1(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        putJsonObject.put(TaskService.EXTRA_GOAL, textSchema("The user's goal for this call.", 400, 1));
        JsonElementBuildersKt.putJsonObject(putJsonObject, "questions", new Function1() { // from class: com.wangzan101.mika.core.calls.PhoneCallTaskKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneCallTaskKt.phoneCallTaskSchema$lambda$3$lambda$1$lambda$0((JsonObjectBuilder) obj);
            }
        });
        putJsonObject.put("context", textSchema$default("Relevant background the user supplied for this call.", 1000, 0, 4, null));
        putJsonObject.put("constraints", textSchema$default("Limits the user gave, including what must not be promised or shared.", 600, 0, 4, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit phoneCallTaskSchema$lambda$3$lambda$1$lambda$0(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "array");
        JsonElementBuildersKt.put(putJsonObject, "description", "Specific questions the user asked the assistant to ask, in order.");
        JsonElementBuildersKt.put(putJsonObject, "maxItems", (Number) 8);
        putJsonObject.put("items", textSchema("One question to ask.", 200, 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit phoneCallTaskSchema$lambda$3$lambda$2(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.add(putJsonArray, TaskService.EXTRA_GOAL);
        return Unit.INSTANCE;
    }

    static /* synthetic */ JsonObject textSchema$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return textSchema(str, i, i2);
    }

    public static final PhoneCallTask parsePhoneCallTask(JsonElement jsonElement) throws ArgError {
        List listEmptyList = null;
        if (jsonElement == null) {
            return null;
        }
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject == null) {
            throw new ArgError("task", "must be an object");
        }
        Set<String> setKeySet = jsonObject.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!fields.contains((String) it.next())) {
                    throw new ArgError("task", "only goal, questions, context and constraints are allowed");
                }
            }
        }
        String text = parseText((JsonElement) jsonObject.get((Object) TaskService.EXTRA_GOAL), "task.goal", 400, 1);
        JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "questions");
        if (jsonElement2 != null) {
            listEmptyList = jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null;
            if (listEmptyList == null) {
                throw new ArgError("task.questions", "must be an array of strings");
            }
            if (listEmptyList.size() > 8) {
                throw new ArgError("task.questions", "must contain at most 8 items");
            }
            List list = listEmptyList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(parseText((JsonElement) it2.next(), "task.questions", 200, 1));
            }
            listEmptyList = Collections.unmodifiableList(arrayList);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new PhoneCallTask(text, listEmptyList, parseText$default((JsonElement) jsonObject.get((Object) "context"), "task.context", 1000, 0, 8, null), parseText$default((JsonElement) jsonObject.get((Object) "constraints"), "task.constraints", 600, 0, 8, null));
    }

    static /* synthetic */ String parseText$default(JsonElement jsonElement, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return parseText(jsonElement, str, i, i2);
    }

    private static final String parseText(JsonElement jsonElement, String str, int i, int i2) throws ArgError {
        String content;
        String string;
        if (jsonElement == null && i2 == 0) {
            return "";
        }
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            JsonPrimitive jsonPrimitive2 = jsonPrimitive.getIsString() ? jsonPrimitive : null;
            if (jsonPrimitive2 != null && (content = jsonPrimitive2.getContent()) != null && (string = StringsKt.trim((CharSequence) content).toString()) != null) {
                if (string.length() < i2) {
                    throw new ArgError(str, "must not be blank");
                }
                if (string.length() <= i) {
                    return string;
                }
                throw new ArgError(str, "must be at most " + i + " characters");
            }
        }
        throw new ArgError(str, "must be a string");
    }

    private static final JsonObject textSchema(String str, int i, int i2) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", str);
        if (i2 > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "minLength", Integer.valueOf(i2));
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxLength", Integer.valueOf(i));
        return jsonObjectBuilder.build();
    }
}
