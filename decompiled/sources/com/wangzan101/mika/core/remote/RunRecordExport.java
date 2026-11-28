package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RunRecordExport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u001e\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/remote/RunRecordExport;", "", "<init>", "()V", "FORMAT", "", "RUN_ID", "Lkotlin/text/Regex;", "getRUN_ID", "()Lkotlin/text/Regex;", "JSON_TEXT", "", "", "of", "Lcom/wangzan101/mika/core/remote/RunRecordExport$Payload;", "record", "Lcom/wangzan101/mika/core/remote/RunExportRecord;", "redact", "Lkotlinx/serialization/json/JsonElement;", InterfacesKt.DESCRIBED_ELEMENT, "putNullable", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "key", "value", "Payload", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunRecordExport {
    public static final int FORMAT = 1;
    public static final RunRecordExport INSTANCE = new RunRecordExport();
    private static final Regex RUN_ID = new Regex("\\d{8}-\\d{6}-[a-z0-9]{6}");
    private static final Set<String> JSON_TEXT = SetsKt.setOf((Object[]) new String[]{"argsJson", "resultJson", "detailJson"});

    private RunRecordExport() {
    }

    public final Regex getRUN_ID() {
        return RUN_ID;
    }

    /* JADX INFO: compiled from: RunRecordExport.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/remote/RunRecordExport$Payload;", "", "json", "Lkotlinx/serialization/json/JsonObject;", "jsonl", "", "<init>", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)V", "getJson", "()Lkotlinx/serialization/json/JsonObject;", "getJsonl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Payload {
        private final JsonObject json;
        private final String jsonl;

        public static /* synthetic */ Payload copy$default(Payload payload, JsonObject jsonObject, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                jsonObject = payload.json;
            }
            if ((i & 2) != 0) {
                str = payload.jsonl;
            }
            return payload.copy(jsonObject, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JsonObject getJson() {
            return this.json;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJsonl() {
            return this.jsonl;
        }

        public final Payload copy(JsonObject json, String jsonl) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(jsonl, "jsonl");
            return new Payload(json, jsonl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.areEqual(this.json, payload.json) && Intrinsics.areEqual(this.jsonl, payload.jsonl);
        }

        public int hashCode() {
            return (this.json.hashCode() * 31) + this.jsonl.hashCode();
        }

        public String toString() {
            return "Payload(json=" + this.json + ", jsonl=" + this.jsonl + ")";
        }

        public Payload(JsonObject json, String jsonl) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(jsonl, "jsonl");
            this.json = json;
            this.jsonl = jsonl;
        }

        public final JsonObject getJson() {
            return this.json;
        }

        public final String getJsonl() {
            return this.jsonl;
        }
    }

    public final Payload of(RunExportRecord record) {
        boolean z;
        JsonObject jsonObjectRedact;
        Intrinsics.checkNotNullParameter(record, "record");
        List<RunEvent> events = record.getEvents();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(events, 10));
        for (RunEvent runEvent : events) {
            if (!(runEvent instanceof RunEvent.Media)) {
                jsonObjectRedact = INSTANCE.redact(RunEvent.INSTANCE.getJson().parseToJsonElement(RunEvent.INSTANCE.encode(runEvent)));
            } else {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "type", "media");
                RunEvent.Media media = (RunEvent.Media) runEvent;
                JsonElementBuildersKt.put(jsonObjectBuilder, "atMs", Long.valueOf(media.getAtMs()));
                JsonElementBuildersKt.put(jsonObjectBuilder, "mediaId", Integer.valueOf(media.getMediaId()));
                JsonElementBuildersKt.put(jsonObjectBuilder, "step", Integer.valueOf(media.getStep()));
                jsonObjectRedact = jsonObjectBuilder.build();
            }
            arrayList.add(jsonObjectRedact);
        }
        ArrayList arrayList2 = arrayList;
        RunSummary summary = record.getSummary();
        JsonNull jsonNullRedact = summary != null ? INSTANCE.redact(RunEvent.INSTANCE.getJson().parseToJsonElement(RunEvent.INSTANCE.getJson().encodeToString(RunSummary.INSTANCE.serializer(), summary))) : null;
        RunSummary summary2 = record.getSummary();
        if ((summary2 != null ? summary2.getEndedAtMs() : null) == null) {
            List<RunEvent> events2 = record.getEvents();
            if (!(events2 instanceof Collection) || !events2.isEmpty()) {
                Iterator<T> it = events2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((RunEvent) it.next()) instanceof RunEvent.TaskEnded) {
                            z = false;
                        }
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "exportFormat", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder2, "partial", Boolean.valueOf(z));
        JsonElementBuildersKt.put(jsonObjectBuilder2, "includesScreenshots", (Boolean) false);
        RunRecordExport runRecordExport = INSTANCE;
        runRecordExport.putNullable(jsonObjectBuilder2, "task_id", record.getTaskId());
        runRecordExport.putNullable(jsonObjectBuilder2, "conversation_id", record.getConversationId());
        runRecordExport.putNullable(jsonObjectBuilder2, "run_id", record.getRunId());
        if (jsonNullRedact == null) {
            jsonNullRedact = JsonNull.INSTANCE;
        }
        jsonObjectBuilder2.put("run", jsonNullRedact);
        JsonObject jsonObjectBuild = jsonObjectBuilder2.build();
        JsonObject jsonObject = new JsonObject(MapsKt.plus(jsonObjectBuild, TuplesKt.to("events", new JsonArray(arrayList2))));
        StringBuilder sb = new StringBuilder();
        sb.append(jsonObjectBuild.toString());
        sb.append('\n');
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            sb.append(((JsonElement) it2.next()).toString());
            sb.append('\n');
        }
        return new Payload(jsonObject, sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0066  */
    /* JADX WARN: Multi-variable type inference failed */
    public final JsonElement redact(JsonElement element) {
        JsonPrimitive jsonPrimitiveRedact;
        Intrinsics.checkNotNullParameter(element, "element");
        if (!(element instanceof JsonObject)) {
            if (!(element instanceof JsonArray)) {
                if (!(element instanceof JsonPrimitive)) {
                    throw new NoWhenBranchMatchedException();
                }
                JsonPrimitive JsonPrimitive = (JsonPrimitive) element;
                if (JsonPrimitive.getIsString()) {
                    JsonPrimitive = JsonElementKt.JsonPrimitive(Redactor.INSTANCE.text(JsonPrimitive.getContent()));
                }
                return JsonPrimitive;
            }
            Iterable iterable = (Iterable) element;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(redact((JsonElement) it.next()));
            }
            return new JsonArray(arrayList);
        }
        Map map = (Map) element;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (JSON_TEXT.contains(str) && (jsonElement instanceof JsonPrimitive)) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                if (jsonPrimitive.getIsString()) {
                    jsonPrimitiveRedact = JsonElementKt.JsonPrimitive(Redactor.INSTANCE.pageData(jsonPrimitive.getContent()));
                } else {
                    jsonPrimitiveRedact = INSTANCE.redact(jsonElement);
                }
            } else {
                jsonPrimitiveRedact = INSTANCE.redact(jsonElement);
            }
            linkedHashMap.put(key, jsonPrimitiveRedact);
        }
        return new JsonObject(linkedHashMap);
    }

    private final void putNullable(JsonObjectBuilder jsonObjectBuilder, String str, String str2) {
        if (str2 == null) {
            jsonObjectBuilder.put(str, JsonNull.INSTANCE);
        } else {
            JsonElementBuildersKt.put(jsonObjectBuilder, str, str2);
        }
    }
}
