package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u0005*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u000e*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/agent/CompletionPlanBlock;", "", "<init>", "()V", "OPEN", "", "BLOCK", "Lkotlin/text/Regex;", "ROOT_KEYS", "", "METRIC_KEYS", "visible", "text", "incompleteStart", "", "extract", "Lcom/wangzan101/mika/core/agent/CompletionPlanBlock$Extracted;", "fromCall", "body", "decode", "bodies", "Lkotlin/sequences/Sequence;", "parse", "Lcom/wangzan101/mika/core/agent/CompletionUpdate;", "root", "Lkotlinx/serialization/json/JsonObject;", "string", "key", "int", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "MAX_BLOCK", "MAX_CRITERIA", "MAX_CRITERION", "Extracted", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompletionPlanBlock {
    private static final int MAX_BLOCK = 8000;
    private static final int MAX_CRITERIA = 12;
    private static final int MAX_CRITERION = 300;
    private static final String OPEN = "<task_progress>";
    public static final CompletionPlanBlock INSTANCE = new CompletionPlanBlock();
    private static final Regex BLOCK = new Regex("<task_progress>(.*?)</task_progress>", RegexOption.DOT_MATCHES_ALL);
    private static final Set<String> ROOT_KEYS = SetsKt.setOf((Object[]) new String[]{"criteria", "metric", "complete", "confirmed"});
    private static final Set<String> METRIC_KEYS = SetsKt.setOf((Object[]) new String[]{"name", "done", "total", "boundary", "scope"});

    private CompletionPlanBlock() {
    }

    /* JADX INFO: compiled from: TaskProgress.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/agent/CompletionPlanBlock$Extracted;", "", "text", "", "updates", "", "Lcom/wangzan101/mika/core/agent/CompletionUpdate;", "errors", "stage", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getText", "()Ljava/lang/String;", "getUpdates", "()Ljava/util/List;", "getErrors", "getStage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Extracted {
        private final List<String> errors;
        private final Integer stage;
        private final String text;
        private final List<CompletionUpdate> updates;

        public Extracted(String text, List<CompletionUpdate> updates, List<String> errors, Integer num) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(updates, "updates");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.text = text;
            this.updates = updates;
            this.errors = errors;
            this.stage = num;
        }

        public final List<String> getErrors() {
            return this.errors;
        }

        public final Integer getStage() {
            return this.stage;
        }

        public final String getText() {
            return this.text;
        }

        public final List<CompletionUpdate> getUpdates() {
            return this.updates;
        }
    }

    public final String visible(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String strReplace = BLOCK.replace(text, "");
        int iIncompleteStart = incompleteStart(strReplace);
        if (iIncompleteStart < 0) {
            return strReplace;
        }
        String strSubstring = strReplace.substring(0, iIncompleteStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final int incompleteStart(String text) {
        String str = text;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, OPEN, 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            return iIndexOf$default;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, Typography.less, 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            return -1;
        }
        String strSubstring = text.substring(iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (strSubstring.length() < 2 || !StringsKt.startsWith$default(OPEN, strSubstring, false, 2, (Object) null)) {
            return -1;
        }
        return iLastIndexOf$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extract$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString();
    }

    public final Extracted extract(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return decode(text, SequencesKt.map(Regex.findAll$default(BLOCK, text, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.agent.CompletionPlanBlock$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CompletionPlanBlock.extract$lambda$0((MatchResult) obj);
            }
        }));
    }

    public final Extracted fromCall(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return decode("", SequencesKt.sequenceOf(body));
    }

    private final Extracted decode(String text, Sequence<String> bodies) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : bodies) {
            if (str.length() > 8000) {
                arrayList2.add("task_progress block is too long");
            } else {
                try {
                    JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(str);
                    Integer intOrNull = null;
                    JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                    if (jsonObject != null) {
                        Map mapMinus = MapsKt.minus(jsonObject, "stage");
                        if (!mapMinus.isEmpty() || !jsonObject.containsKey((Object) "stage")) {
                            arrayList.add(INSTANCE.parse(new JsonObject(mapMinus)));
                        }
                        if (jsonObject.containsKey((Object) "stage")) {
                            Object obj = jsonObject.get((Object) "stage");
                            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                            if (jsonPrimitive != null) {
                                if (jsonPrimitive.getIsString()) {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null) {
                                    intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                }
                            }
                            if (intOrNull == null || intOrNull.intValue() <= 0) {
                                throw new IllegalArgumentException("invalid stage ordinal".toString());
                            }
                            linkedHashSet.add(intOrNull);
                        } else {
                            continue;
                        }
                    } else {
                        throw new IllegalArgumentException("task_progress must be a JSON object");
                    }
                } catch (Exception e) {
                    ArrayList arrayList3 = arrayList2;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "invalid task_progress block";
                    }
                    arrayList3.add(message);
                }
            }
        }
        if (incompleteStart(BLOCK.replace(text, "")) >= 0) {
            arrayList2.add("unclosed task_progress block");
        }
        return new Extracted(StringsKt.trim((CharSequence) visible(text)).toString(), arrayList, arrayList2, (Integer) CollectionsKt.singleOrNull(linkedHashSet));
    }

    private final CompletionUpdate parse(JsonObject root) {
        ArrayList arrayList;
        Set setEmptySet;
        MetricUpdate metricUpdate;
        Set set;
        String str;
        Integer num;
        Integer num2;
        String str2;
        Boolean boolValueOf;
        String string;
        String content;
        String string2;
        Set<String> setKeySet = root.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!ROOT_KEYS.contains((String) it.next())) {
                    throw new IllegalArgumentException("unknown task_progress field".toString());
                }
            }
        }
        JsonElement jsonElement = (JsonElement) root.get("criteria");
        if (jsonElement != null) {
            JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
            if (jsonArray == null) {
                throw new IllegalArgumentException("criteria must be an array");
            }
            int size = jsonArray.size();
            if (1 > size || size >= 13) {
                throw new IllegalArgumentException("criteria must contain 1..12 items".toString());
            }
            JsonArray jsonArray2 = jsonArray;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
            for (JsonElement jsonElement2 : jsonArray2) {
                JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                if (jsonPrimitive != null) {
                    if (!jsonPrimitive.getIsString()) {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null && (string2 = StringsKt.trim((CharSequence) content).toString()) != null) {
                        if (string2.length() <= 0 || string2.length() > 300) {
                            throw new IllegalArgumentException("criterion is empty or too long".toString());
                        }
                        arrayList2.add(string2);
                    }
                }
                throw new IllegalArgumentException("criterion must be a string");
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        JsonElement jsonElement3 = (JsonElement) root.get("confirmed");
        if (jsonElement3 != null) {
            JsonArray jsonArray3 = jsonElement3 instanceof JsonArray ? (JsonArray) jsonElement3 : null;
            if (jsonArray3 == null) {
                throw new IllegalArgumentException("confirmed must be an array");
            }
            if (jsonArray3.size() > 12) {
                throw new IllegalArgumentException("too many confirmations".toString());
            }
            JsonArray jsonArray4 = jsonArray3;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray4, 10));
            for (JsonElement jsonElement4 : jsonArray4) {
                JsonObject jsonObject = jsonElement4 instanceof JsonObject ? (JsonObject) jsonElement4 : null;
                if (jsonObject == null) {
                    throw new IllegalArgumentException("invalid confirmation");
                }
                int length = 0;
                if (!Intrinsics.areEqual(jsonObject.keySet(), SetsKt.setOf((Object[]) new String[]{"id", "evidence"}))) {
                    throw new IllegalArgumentException("confirmation needs id and evidence".toString());
                }
                CompletionPlanBlock completionPlanBlock = INSTANCE;
                String strString = completionPlanBlock.string(jsonObject, "evidence");
                if (strString != null && (string = StringsKt.trim((CharSequence) strString).toString()) != null) {
                    length = string.length();
                }
                if (1 > length || length >= 301) {
                    throw new IllegalArgumentException("missing or oversized evidence".toString());
                }
                Integer numM7506int = completionPlanBlock.m7506int(jsonObject, "id");
                if (numM7506int == null) {
                    throw new IllegalArgumentException("missing criterion ID");
                }
                arrayList3.add(Integer.valueOf(numM7506int.intValue()));
            }
            setEmptySet = CollectionsKt.toSet(arrayList3);
        } else {
            setEmptySet = null;
        }
        JsonElement jsonElement5 = (JsonElement) root.get("metric");
        if (jsonElement5 != null) {
            JsonObject jsonObject2 = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
            if (jsonObject2 == null) {
                throw new IllegalArgumentException("metric must be an object");
            }
            Set<String> setKeySet2 = jsonObject2.keySet();
            if (!(setKeySet2 instanceof Collection) || !setKeySet2.isEmpty()) {
                Iterator<T> it2 = setKeySet2.iterator();
                while (it2.hasNext()) {
                    if (!METRIC_KEYS.contains((String) it2.next())) {
                        throw new IllegalArgumentException("unknown metric field".toString());
                    }
                }
            }
            if (jsonObject2.isEmpty()) {
                throw new IllegalArgumentException("metric must not be empty".toString());
            }
            CompletionPlanBlock completionPlanBlock2 = INSTANCE;
            String strString2 = completionPlanBlock2.string(jsonObject2, "name");
            if (strString2 == null) {
                str = null;
            } else {
                if (StringsKt.isBlank(strString2) || strString2.length() > 80) {
                    throw new IllegalArgumentException("invalid metric.name".toString());
                }
                str = strString2;
            }
            Integer numM7506int2 = completionPlanBlock2.m7506int(jsonObject2, "done");
            if (numM7506int2 == null) {
                num = null;
            } else {
                if (numM7506int2.intValue() < 0) {
                    throw new IllegalArgumentException("metric.done must be non-negative".toString());
                }
                num = numM7506int2;
            }
            Integer numM7506int3 = completionPlanBlock2.m7506int(jsonObject2, "total");
            if (numM7506int3 == null) {
                num2 = null;
            } else {
                if (numM7506int3.intValue() <= 0) {
                    throw new IllegalArgumentException("metric.total must be positive".toString());
                }
                Unit unit = Unit.INSTANCE;
                num2 = numM7506int3;
            }
            String strString3 = completionPlanBlock2.string(jsonObject2, "boundary");
            if (strString3 == null) {
                str2 = null;
            } else {
                if (strString3.length() > 200) {
                    throw new IllegalArgumentException("metric.boundary is too long".toString());
                }
                Unit unit2 = Unit.INSTANCE;
                str2 = strString3;
            }
            String strString4 = completionPlanBlock2.string(jsonObject2, "scope");
            if (strString4 == null) {
                boolValueOf = null;
            } else {
                if (!Intrinsics.areEqual(strString4, "part") && !Intrinsics.areEqual(strString4, "task")) {
                    throw new IllegalArgumentException("unknown metric scope".toString());
                }
                boolValueOf = Boolean.valueOf(Intrinsics.areEqual(strString4, "part"));
            }
            metricUpdate = new MetricUpdate(str, num, num2, str2, boolValueOf);
            if (metricUpdate.getDone() != null && metricUpdate.getTotal() != null && metricUpdate.getDone().intValue() > metricUpdate.getTotal().intValue()) {
                throw new IllegalArgumentException("metric.done exceeds total".toString());
            }
        } else {
            metricUpdate = null;
        }
        Object obj = root.get("complete");
        JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        Boolean booleanOrNull = jsonPrimitive2 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive2) : null;
        if (root.containsKey("complete") && booleanOrNull == null) {
            throw new IllegalArgumentException("complete must be boolean".toString());
        }
        if (arrayList == null && metricUpdate == null && booleanOrNull == null && ((set = setEmptySet) == null || set.isEmpty())) {
            throw new IllegalArgumentException("empty task_progress update".toString());
        }
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        return new CompletionUpdate(arrayList, metricUpdate, booleanOrNull, setEmptySet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        if (r2 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String string(kotlinx.serialization.json.JsonObject r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.Object r1 = r2.get(r3)
            kotlinx.serialization.json.JsonElement r1 = (kotlinx.serialization.json.JsonElement) r1
            r2 = 0
            if (r1 == 0) goto L3c
            boolean r0 = r1 instanceof kotlinx.serialization.json.JsonPrimitive
            if (r0 == 0) goto L10
            kotlinx.serialization.json.JsonPrimitive r1 = (kotlinx.serialization.json.JsonPrimitive) r1
            goto L11
        L10:
            r1 = r2
        L11:
            if (r1 == 0) goto L23
            boolean r0 = r1.getIsString()
            if (r0 == 0) goto L1a
            r2 = r1
        L1a:
            if (r2 == 0) goto L23
            java.lang.String r2 = r2.getContent()
            if (r2 == 0) goto L23
            goto L3c
        L23:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " must be a string"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L3c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.CompletionPlanBlock.string(kotlinx.serialization.json.JsonObject, java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private final Integer m7506int(JsonObject jsonObject, String str) {
        Integer intOrNull;
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) str);
        if (jsonElement == null) {
            return null;
        }
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) {
            throw new IllegalArgumentException(str + " must be an integer");
        }
        return Integer.valueOf(intOrNull.intValue());
    }
}
