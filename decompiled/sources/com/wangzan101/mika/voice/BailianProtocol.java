package com.wangzan101.mika.voice;

import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BailianProtocol.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/voice/BailianProtocol;", "Lcom/wangzan101/mika/voice/LiveAsrProtocol;", ProviderStore.USE_MODEL, "", "language", "Lcom/wangzan101/mika/voice/AsrLanguage;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/voice/AsrLanguage;)V", "taskId", "sentences", "Ljava/util/SortedMap;", "", "ended", "", "packetGapMs", "", "getPacketGapMs", "()J", "opening", "", "closing", "read", "Lcom/wangzan101/mika/voice/LiveAsrUpdate;", "message", "sentence", "root", "Lkotlinx/serialization/json/JsonObject;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BailianProtocol implements LiveAsrProtocol {
    private final Set<Integer> ended;
    private final AsrLanguage language;
    private final String model;
    private final long packetGapMs;
    private final SortedMap<Integer, String> sentences;
    private final String taskId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static final String DEFAULT_MODEL = "fun-asr-realtime";
    private static final List<String> MODELS = CollectionsKt.listOf((Object[]) new String[]{DEFAULT_MODEL, "paraformer-realtime-v2", "qwen-audio-3.1-asr-flash-message"});
    private static final List<String> AUTH_CODES = CollectionsKt.listOf((Object[]) new String[]{"ApiKey", "Access", "Arrearage", "Unauthorized", "Forbidden", "Permission"});

    public BailianProtocol(String model, AsrLanguage language) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(language, "language");
        this.model = model;
        this.language = language;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.taskId = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        this.sentences = MapsKt.sortedMapOf(new Pair[0]);
        this.ended = new LinkedHashSet();
        this.packetGapMs = 50L;
    }

    public /* synthetic */ BailianProtocol(String str, AsrLanguage asrLanguage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? AsrLanguage.Auto : asrLanguage);
    }

    @Override // com.wangzan101.mika.voice.LiveAsrProtocol
    public long getPacketGapMs() {
        return this.packetGapMs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit opening$lambda$5$lambda$0(BailianProtocol bailianProtocol, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "action", "run-task");
        JsonElementBuildersKt.put(putJsonObject, "task_id", bailianProtocol.taskId);
        JsonElementBuildersKt.put(putJsonObject, "streaming", "duplex");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit opening$lambda$5$lambda$4(final BailianProtocol bailianProtocol, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "task_group", AudioCapabilityKt.AUDIO);
        JsonElementBuildersKt.put(putJsonObject, "task", "asr");
        JsonElementBuildersKt.put(putJsonObject, "function", "recognition");
        JsonElementBuildersKt.put(putJsonObject, ProviderStore.USE_MODEL, bailianProtocol.model);
        JsonElementBuildersKt.putJsonObject(putJsonObject, "parameters", new Function1() { // from class: com.wangzan101.mika.voice.BailianProtocol$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BailianProtocol.opening$lambda$5$lambda$4$lambda$2(this.f$0, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(putJsonObject, "input", new Function1() { // from class: com.wangzan101.mika.voice.BailianProtocol$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BailianProtocol.opening$lambda$5$lambda$4$lambda$3((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit opening$lambda$5$lambda$4$lambda$2(BailianProtocol bailianProtocol, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "format", "pcm");
        JsonElementBuildersKt.put(putJsonObject, "sample_rate", (Number) 16000);
        if (bailianProtocol.language != AsrLanguage.Auto) {
            JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
            jsonArrayBuilder.add(JsonElementKt.JsonPrimitive(bailianProtocol.language.getCode()));
            Unit unit = Unit.INSTANCE;
            putJsonObject.put("language_hints", jsonArrayBuilder.build());
        }
        if (StringsKt.startsWith$default(bailianProtocol.model, "qwen-audio", false, 2, (Object) null)) {
            JsonElementBuildersKt.put(putJsonObject, "intermediate_result_enabled", (Boolean) true);
        } else {
            JsonElementBuildersKt.put(putJsonObject, "heartbeat", (Boolean) true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit opening$lambda$5$lambda$4$lambda$3(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closing$lambda$9$lambda$6(BailianProtocol bailianProtocol, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "action", "finish-task");
        JsonElementBuildersKt.put(putJsonObject, "task_id", bailianProtocol.taskId);
        JsonElementBuildersKt.put(putJsonObject, "streaming", "duplex");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closing$lambda$9$lambda$8(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "input", new Function1() { // from class: com.wangzan101.mika.voice.BailianProtocol$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BailianProtocol.closing$lambda$9$lambda$8$lambda$7((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closing$lambda$9$lambda$8$lambda$7(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.wangzan101.mika.voice.LiveAsrProtocol
    public LiveAsrUpdate read(String message) throws LiveAsrError {
        String contentOrNull;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        Intrinsics.checkNotNullParameter(message, "message");
        JsonObject jsonObject = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(message));
        Object obj = jsonObject.get("header");
        String contentOrNull2 = null;
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 == null) {
            return LiveAsrUpdate.None.INSTANCE;
        }
        JsonElement jsonElement = (JsonElement) jsonObject2.get((Object) NotificationCompat.CATEGORY_EVENT);
        if (jsonElement != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) != null) {
            contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2);
        }
        if (contentOrNull2 != null) {
            switch (contentOrNull2.hashCode()) {
                case -486706246:
                    if (contentOrNull2.equals("task-finished")) {
                        Collection<String> collectionValues = this.sentences.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        return new LiveAsrUpdate.Ended(LiveAsrKt.joinAsr(CollectionsKt.toList(collectionValues)));
                    }
                    break;
                case 224360837:
                    if (contentOrNull2.equals("task-failed")) {
                        JsonElement jsonElement2 = (JsonElement) jsonObject2.get((Object) "error_code");
                        if (jsonElement2 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                            contentOrNull = EnvironmentCompat.MEDIA_UNKNOWN;
                        }
                        List<String> list = AUTH_CODES;
                        boolean z = false;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                if (StringsKt.contains((CharSequence) contentOrNull, (CharSequence) it.next(), true)) {
                                    z = true;
                                }
                            }
                        }
                        throw new LiveAsrError(contentOrNull, z);
                    }
                    break;
                case 396329951:
                    if (contentOrNull2.equals("result-generated")) {
                        return sentence(jsonObject);
                    }
                    break;
                case 1849623609:
                    if (contentOrNull2.equals("task-started")) {
                        return LiveAsrUpdate.Started.INSTANCE;
                    }
                    break;
            }
        }
        return LiveAsrUpdate.None.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b0 A[PHI: r3
  0x00b0: PHI (r3v17 java.lang.Integer) = (r3v7 java.lang.Integer), (r3v20 java.lang.Integer) binds: [B:44:0x00ae, B:41:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    private final LiveAsrUpdate sentence(JsonObject root) {
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        String string;
        Integer intOrNull;
        int iIntValue;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        JsonPrimitive jsonPrimitive4;
        JsonPrimitive jsonPrimitive5;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonObject jsonObject2;
        JsonElement jsonElement2 = (JsonElement) root.get("payload");
        JsonElement jsonElement3 = (jsonElement2 == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement2)) == null || (jsonElement = (JsonElement) jsonObject.get((Object) "output")) == null || (jsonObject2 = JsonElementKt.getJsonObject(jsonElement)) == null) ? null : (JsonElement) jsonObject2.get((Object) "sentence");
        JsonObject jsonObject3 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
        if (jsonObject3 == null) {
            return LiveAsrUpdate.None.INSTANCE;
        }
        JsonElement jsonElement4 = (JsonElement) jsonObject3.get((Object) "heartbeat");
        boolean zAreEqual = false;
        if ((jsonElement4 == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null) ? false : Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive5), (Object) true)) {
            return LiveAsrUpdate.None.INSTANCE;
        }
        JsonElement jsonElement5 = (JsonElement) jsonObject3.get((Object) "text");
        if (jsonElement5 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (string = StringsKt.trim((CharSequence) contentOrNull).toString()) == null) {
            return LiveAsrUpdate.None.INSTANCE;
        }
        JsonElement jsonElement6 = (JsonElement) jsonObject3.get((Object) "sentence_id");
        if (jsonElement6 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement6)) == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive4)) == null) {
            Set<Integer> setKeySet = this.sentences.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            intOrNull = (Integer) CollectionsKt.lastOrNull(setKeySet);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 1;
            }
        } else {
            iIntValue = intOrNull.intValue();
        }
        if (this.ended.contains(Integer.valueOf(iIntValue))) {
            JsonElement jsonElement7 = (JsonElement) jsonObject3.get((Object) "sentence_end");
            if (!((jsonElement7 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement7)) == null) ? false : Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive3), (Object) true))) {
                return LiveAsrUpdate.None.INSTANCE;
            }
        }
        this.sentences.put(Integer.valueOf(iIntValue), string);
        JsonElement jsonElement8 = (JsonElement) jsonObject3.get((Object) "sentence_end");
        if (jsonElement8 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null) {
            zAreEqual = Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) true);
        }
        if (zAreEqual) {
            this.ended.add(Integer.valueOf(iIntValue));
        }
        Set<Integer> setKeySet2 = this.sentences.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet2) {
            if (!this.ended.contains((Integer) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        SortedMap<Integer, String> sortedMap = this.sentences;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, String> entry : sortedMap.entrySet()) {
            if (this.ended.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String strJoinAsr = LiveAsrKt.joinAsr(CollectionsKt.toList(linkedHashMap.values()));
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add((String) MapsKt.getValue(this.sentences, (Integer) it.next()));
        }
        return new LiveAsrUpdate.Text(strJoinAsr, LiveAsrKt.joinAsr(arrayList4));
    }

    /* JADX INFO: compiled from: BailianProtocol.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/voice/BailianProtocol$Companion;", "", "<init>", "()V", "DEFAULT_MODEL", "", "MODELS", "", "getMODELS", "()Ljava/util/List;", "AUTH_CODES", VoiceVendors.F_WORKSPACE, "input", "validModel", "", ProviderStore.USE_MODEL, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getMODELS() {
            return BailianProtocol.MODELS;
        }

        public final String workspace(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            String lowerCase = StringsKt.trim((CharSequence) input).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str = lowerCase;
            if (str.length() == 0) {
                return "";
            }
            if (!new Regex("[a-z0-9-]{1,63}").matches(str) || StringsKt.startsWith$default(lowerCase, "-", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, "-", false, 2, (Object) null)) {
                return null;
            }
            if (!StringsKt.startsWith$default(lowerCase, "llm-", false, 2, (Object) null)) {
                lowerCase = "llm-" + lowerCase;
            }
            if (lowerCase.length() > 63 || Intrinsics.areEqual(lowerCase, "llm-")) {
                return null;
            }
            return lowerCase;
        }

        public final boolean validModel(String model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new Regex("[A-Za-z0-9._-]{1,80}").matches(StringsKt.trim((CharSequence) model).toString());
        }
    }

    @Override // com.wangzan101.mika.voice.LiveAsrProtocol
    public List<String> opening() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "header", new Function1() { // from class: com.wangzan101.mika.voice.BailianProtocol$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BailianProtocol.opening$lambda$5$lambda$0(this.f$0, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "payload", new Function1() { // from class: com.wangzan101.mika.voice.BailianProtocol$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BailianProtocol.opening$lambda$5$lambda$4(this.f$0, (JsonObjectBuilder) obj);
            }
        });
        return CollectionsKt.listOf(jsonObjectBuilder.build().toString());
    }

    @Override // com.wangzan101.mika.voice.LiveAsrProtocol
    public List<String> closing() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "header", new Function1() { // from class: com.wangzan101.mika.voice.BailianProtocol$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BailianProtocol.closing$lambda$9$lambda$6(this.f$0, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "payload", new Function1() { // from class: com.wangzan101.mika.voice.BailianProtocol$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BailianProtocol.closing$lambda$9$lambda$8((JsonObjectBuilder) obj);
            }
        });
        return CollectionsKt.listOf(jsonObjectBuilder.build().toString());
    }
}
