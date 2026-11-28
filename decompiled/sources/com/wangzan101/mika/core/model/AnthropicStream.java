package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AnthropicModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0003J\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/model/AnthropicStream;", "", "endpoint", "", "onText", "Lkotlin/Function1;", "", "usageOf", "Lkotlinx/serialization/json/JsonElement;", "Lcom/wangzan101/mika/core/model/Usage;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "json", "Lkotlinx/serialization/json/Json;", "blocks", "Ljava/util/SortedMap;", "", "Lcom/wangzan101/mika/core/model/AnthropicStream$Block;", "visible", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "usage", "Lkotlinx/serialization/json/JsonObject;", HelperHandoff.KEY_REASON, "stopped", "", "accept", McpCategory.DATA, RunFacts.LEGACY_FINISH, "Lcom/wangzan101/mika/core/model/ModelReply;", "Block", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class AnthropicStream {
    private final SortedMap<Integer, Block> blocks;
    private final String endpoint;
    private final Json json;
    private final Function1<String, Unit> onText;
    private String reason;
    private boolean stopped;
    private JsonObject usage;
    private final Function1<JsonElement, Usage> usageOf;
    private final StringBuilder visible;

    /* JADX WARN: Multi-variable type inference failed */
    public AnthropicStream(String endpoint, Function1<? super String, Unit> onText, Function1<? super JsonElement, Usage> usageOf) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(onText, "onText");
        Intrinsics.checkNotNullParameter(usageOf, "usageOf");
        this.endpoint = endpoint;
        this.onText = onText;
        this.usageOf = usageOf;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.AnthropicStream$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnthropicStream.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.blocks = MapsKt.sortedMapOf(new Pair[0]);
        this.visible = new StringBuilder();
    }

    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0006\u001a\u00060\u0007j\u0002`\b\u0012\f\b\u0002\u0010\t\u001a\u00060\u0007j\u0002`\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u000b\u001a\u00060\u0007j\u0002`\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\r\u0010\u001c\u001a\u00060\u0007j\u0002`\bHÆ\u0003J\r\u0010\u001d\u001a\u00060\u0007j\u0002`\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\r\u0010\u001f\u001a\u00060\u0007j\u0002`\bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003Je\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\f\b\u0002\u0010\u0006\u001a\u00060\u0007j\u0002`\b2\f\b\u0002\u0010\t\u001a\u00060\u0007j\u0002`\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\f\b\u0002\u0010\u000b\u001a\u00060\u0007j\u0002`\b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\u0006\u001a\u00060\u0007j\u0002`\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u00060\u0007j\u0002`\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\u000b\u001a\u00060\u0007j\u0002`\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/model/AnthropicStream$Block;", "", "type", "", "id", "name", "text", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "input", "initialInput", "signature", McpCategory.DATA, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getId", "getName", "getText", "()Ljava/lang/StringBuilder;", "getInput", "getInitialInput", "getSignature", "getData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Block {
        private final String data;
        private final String id;
        private final String initialInput;
        private final StringBuilder input;
        private final String name;
        private final StringBuilder signature;
        private final StringBuilder text;
        private final String type;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final StringBuilder getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final StringBuilder getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getInitialInput() {
            return this.initialInput;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final StringBuilder getSignature() {
            return this.signature;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getData() {
            return this.data;
        }

        public final Block copy(String type, String id, String name, StringBuilder text, StringBuilder input, String initialInput, StringBuilder signature, String data) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(initialInput, "initialInput");
            Intrinsics.checkNotNullParameter(signature, "signature");
            Intrinsics.checkNotNullParameter(data, "data");
            return new Block(type, id, name, text, input, initialInput, signature, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Block)) {
                return false;
            }
            Block block = (Block) other;
            return Intrinsics.areEqual(this.type, block.type) && Intrinsics.areEqual(this.id, block.id) && Intrinsics.areEqual(this.name, block.name) && Intrinsics.areEqual(this.text, block.text) && Intrinsics.areEqual(this.input, block.input) && Intrinsics.areEqual(this.initialInput, block.initialInput) && Intrinsics.areEqual(this.signature, block.signature) && Intrinsics.areEqual(this.data, block.data);
        }

        public int hashCode() {
            return (((((((((((((this.type.hashCode() * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.text.hashCode()) * 31) + this.input.hashCode()) * 31) + this.initialInput.hashCode()) * 31) + this.signature.hashCode()) * 31) + this.data.hashCode();
        }

        public String toString() {
            String str = this.type;
            String str2 = this.id;
            String str3 = this.name;
            StringBuilder sb = this.text;
            StringBuilder sb2 = this.input;
            return "Block(type=" + str + ", id=" + str2 + ", name=" + str3 + ", text=" + ((Object) sb) + ", input=" + ((Object) sb2) + ", initialInput=" + this.initialInput + ", signature=" + ((Object) this.signature) + ", data=" + this.data + ")";
        }

        public Block(String type, String id, String name, StringBuilder text, StringBuilder input, String initialInput, StringBuilder signature, String data) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(initialInput, "initialInput");
            Intrinsics.checkNotNullParameter(signature, "signature");
            Intrinsics.checkNotNullParameter(data, "data");
            this.type = type;
            this.id = id;
            this.name = name;
            this.text = text;
            this.input = input;
            this.initialInput = initialInput;
            this.signature = signature;
            this.data = data;
        }

        public /* synthetic */ Block(String str, String str2, String str3, StringBuilder sb, StringBuilder sb2, String str4, StringBuilder sb3, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? new StringBuilder() : sb, (i & 16) != 0 ? new StringBuilder() : sb2, (i & 32) != 0 ? "{}" : str4, (i & 64) != 0 ? new StringBuilder() : sb3, (i & 128) == 0 ? str5 : "");
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getType() {
            return this.type;
        }

        public final String getInitialInput() {
            return this.initialInput;
        }

        public final StringBuilder getInput() {
            return this.input;
        }

        public final StringBuilder getText() {
            return this.text;
        }

        public final String getData() {
            return this.data;
        }

        public final StringBuilder getSignature() {
            return this.signature;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean accept(String data) throws ModelError {
        String contentOrNull;
        Integer intOrNull;
        String contentOrNull2;
        String contentOrNull3;
        String contentOrNull4;
        String contentOrNull5;
        Integer intOrNull2;
        String contentOrNull6;
        String string;
        String contentOrNull7;
        String contentOrNull8;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            JsonObject jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(data));
            Object obj = jsonObject.get((Object) "type");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            String contentOrNull9 = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
            if (contentOrNull9 != null) {
                switch (contentOrNull9.hashCode()) {
                    case -1286099654:
                        if (contentOrNull9.equals("message_stop")) {
                            this.stopped = true;
                        }
                        break;
                    case -1228685952:
                        if (contentOrNull9.equals("message_delta")) {
                            Object obj2 = jsonObject.get((Object) "delta");
                            JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                            JsonElement jsonElement = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "stop_reason") : null;
                            JsonPrimitive jsonPrimitive2 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                            if (jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                                contentOrNull = this.reason;
                            }
                            this.reason = contentOrNull;
                            Object obj3 = jsonObject.get((Object) "usage");
                            JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                            if (jsonObject3 != null) {
                                JsonObject jsonObjectEmptyMap = this.usage;
                                if (jsonObjectEmptyMap == null) {
                                    jsonObjectEmptyMap = MapsKt.emptyMap();
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry<String, JsonElement> entry : jsonObject3.entrySet()) {
                                    JsonElement value = entry.getValue();
                                    JsonPrimitive jsonPrimitive3 = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
                                    if ((jsonPrimitive3 != null ? JsonElementKt.getIntOrNull(jsonPrimitive3) : null) != null) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                this.usage = new JsonObject(MapsKt.plus(jsonObjectEmptyMap, linkedHashMap));
                            }
                        }
                        break;
                    case -1214396886:
                        if (contentOrNull9.equals("message_start")) {
                            Object obj4 = jsonObject.get((Object) "message");
                            JsonObject jsonObject4 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                            JsonElement jsonElement2 = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "usage") : null;
                            this.usage = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                        }
                        break;
                    case 96784904:
                        if (contentOrNull9.equals("error")) {
                            ModelError modelErrorStreamError = ModelHttp.INSTANCE.streamError(jsonObject);
                            if (modelErrorStreamError == null) {
                                modelErrorStreamError = new ModelError.BadResponse(StringsKt.take(String.valueOf(jsonObject.get((Object) "error")), 200), null, 2, null);
                            }
                            throw modelErrorStreamError;
                        }
                        break;
                    case 1521756864:
                        if (contentOrNull9.equals("content_block_delta")) {
                            Object obj5 = jsonObject.get((Object) "index");
                            JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                            if (jsonPrimitive4 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive4)) == null) {
                                return false;
                            }
                            Block block = this.blocks.get(Integer.valueOf(intOrNull.intValue()));
                            if (block == null) {
                                return false;
                            }
                            Object obj6 = jsonObject.get((Object) "delta");
                            JsonObject jsonObject5 = obj6 instanceof JsonObject ? (JsonObject) obj6 : null;
                            if (jsonObject5 == null) {
                                return false;
                            }
                            Object obj7 = jsonObject5.get((Object) "type");
                            JsonPrimitive jsonPrimitive5 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                            String contentOrNull10 = jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null;
                            if (contentOrNull10 != null) {
                                switch (contentOrNull10.hashCode()) {
                                    case -2114712026:
                                        if (contentOrNull10.equals("text_delta")) {
                                            Object obj8 = jsonObject5.get((Object) "text");
                                            JsonPrimitive jsonPrimitive6 = obj8 instanceof JsonPrimitive ? (JsonPrimitive) obj8 : null;
                                            if (jsonPrimitive6 != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive6)) != null) {
                                                block.getText().append(contentOrNull2);
                                                this.visible.append(contentOrNull2);
                                                Function1<String, Unit> function1 = this.onText;
                                                String string2 = this.visible.toString();
                                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                function1.invoke(string2);
                                            }
                                        }
                                        break;
                                    case -573591447:
                                        if (contentOrNull10.equals("thinking_delta")) {
                                            Object obj9 = jsonObject5.get((Object) "thinking");
                                            JsonPrimitive jsonPrimitive7 = obj9 instanceof JsonPrimitive ? (JsonPrimitive) obj9 : null;
                                            if (jsonPrimitive7 != null && (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive7)) != null) {
                                                block.getText().append(contentOrNull3);
                                            }
                                        }
                                        break;
                                    case -538519242:
                                        if (contentOrNull10.equals("input_json_delta")) {
                                            Object obj10 = jsonObject5.get((Object) "partial_json");
                                            JsonPrimitive jsonPrimitive8 = obj10 instanceof JsonPrimitive ? (JsonPrimitive) obj10 : null;
                                            if (jsonPrimitive8 != null && (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive8)) != null) {
                                                block.getInput().append(contentOrNull4);
                                            }
                                        }
                                        break;
                                    case -290239119:
                                        if (contentOrNull10.equals("signature_delta")) {
                                            Object obj11 = jsonObject5.get((Object) "signature");
                                            JsonPrimitive jsonPrimitive9 = obj11 instanceof JsonPrimitive ? (JsonPrimitive) obj11 : null;
                                            if (jsonPrimitive9 != null && (contentOrNull5 = JsonElementKt.getContentOrNull(jsonPrimitive9)) != null) {
                                                block.getSignature().append(contentOrNull5);
                                            }
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case 1536045930:
                        if (contentOrNull9.equals("content_block_start")) {
                            Object obj12 = jsonObject.get((Object) "index");
                            JsonPrimitive jsonPrimitive10 = obj12 instanceof JsonPrimitive ? (JsonPrimitive) obj12 : null;
                            if (jsonPrimitive10 != null && (intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive10)) != null) {
                                int iIntValue = intOrNull2.intValue();
                                Object obj13 = jsonObject.get((Object) "content_block");
                                JsonObject jsonObject6 = obj13 instanceof JsonObject ? (JsonObject) obj13 : null;
                                if (jsonObject6 == null) {
                                    return false;
                                }
                                Object obj14 = jsonObject6.get((Object) "type");
                                JsonPrimitive jsonPrimitive11 = obj14 instanceof JsonPrimitive ? (JsonPrimitive) obj14 : null;
                                if (jsonPrimitive11 != null && (contentOrNull6 = JsonElementKt.getContentOrNull(jsonPrimitive11)) != null) {
                                    SortedMap<Integer, Block> sortedMap = this.blocks;
                                    Integer numValueOf = Integer.valueOf(iIntValue);
                                    Object obj15 = jsonObject6.get((Object) "id");
                                    JsonPrimitive jsonPrimitive12 = obj15 instanceof JsonPrimitive ? (JsonPrimitive) obj15 : null;
                                    String contentOrNull11 = jsonPrimitive12 != null ? JsonElementKt.getContentOrNull(jsonPrimitive12) : null;
                                    String str = contentOrNull11 == null ? "" : contentOrNull11;
                                    Object obj16 = jsonObject6.get((Object) "name");
                                    JsonPrimitive jsonPrimitive13 = obj16 instanceof JsonPrimitive ? (JsonPrimitive) obj16 : null;
                                    String contentOrNull12 = jsonPrimitive13 != null ? JsonElementKt.getContentOrNull(jsonPrimitive13) : null;
                                    String str2 = contentOrNull12 == null ? "" : contentOrNull12;
                                    JsonElement jsonElement3 = (JsonElement) jsonObject6.get((Object) "input");
                                    if (jsonElement3 == null || (string = jsonElement3.toString()) == null) {
                                        string = "{}";
                                    }
                                    String str3 = string;
                                    Object obj17 = jsonObject6.get((Object) McpCategory.DATA);
                                    JsonPrimitive jsonPrimitive14 = obj17 instanceof JsonPrimitive ? (JsonPrimitive) obj17 : null;
                                    String contentOrNull13 = jsonPrimitive14 != null ? JsonElementKt.getContentOrNull(jsonPrimitive14) : null;
                                    Block block2 = new Block(contentOrNull6, str, str2, null, null, str3, null, contentOrNull13 == null ? "" : contentOrNull13, 88, null);
                                    Object obj18 = jsonObject6.get((Object) "signature");
                                    JsonPrimitive jsonPrimitive15 = obj18 instanceof JsonPrimitive ? (JsonPrimitive) obj18 : null;
                                    if (jsonPrimitive15 != null && (contentOrNull8 = JsonElementKt.getContentOrNull(jsonPrimitive15)) != null) {
                                        if (contentOrNull8.length() <= 0) {
                                            contentOrNull8 = null;
                                        }
                                        if (contentOrNull8 != null) {
                                            block2.getSignature().append(contentOrNull8);
                                        }
                                    }
                                    Object obj19 = jsonObject6.get((Object) "text");
                                    JsonPrimitive jsonPrimitive16 = obj19 instanceof JsonPrimitive ? (JsonPrimitive) obj19 : null;
                                    if (jsonPrimitive16 != null && (contentOrNull7 = JsonElementKt.getContentOrNull(jsonPrimitive16)) != null) {
                                        String str4 = contentOrNull7.length() > 0 ? contentOrNull7 : null;
                                        if (str4 != null) {
                                            block2.getText().append(str4);
                                            this.visible.append(str4);
                                            Function1<String, Unit> function2 = this.onText;
                                            String string3 = this.visible.toString();
                                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                            function2.invoke(string3);
                                        }
                                    }
                                    sortedMap.put(numValueOf, block2);
                                }
                                break;
                            }
                            return false;
                        }
                        break;
                }
            }
            return this.stopped;
        } catch (Exception e) {
            throw new ModelError.BadResponse("流式响应不是合法 JSON", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:76:0x0169  */
    /* JADX WARN: Code duplicated, block: B:85:0x0182  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ModelReply finish() throws ModelError.StreamCut, ModelError.BadResponse {
        StopReason stopReason;
        if (!this.stopped && this.reason == null) {
            throw new ModelError.StreamCut();
        }
        Collection<Block> collectionValues = this.blocks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Block block : collectionValues) {
            String type = block.getType();
            Part.ToolCall toolCall = null;
            toolCall = null;
            toolCall = null;
            toolCall = null;
            toolCall = null;
            switch (type.hashCode()) {
                case -983248288:
                    if (type.equals("tool_use")) {
                        if (block.getId().length() == 0 || block.getName().length() == 0) {
                            throw new ModelError.BadResponse("工具调用流缺少名称或编号", null, 2, null);
                        }
                        String id = block.getId();
                        String name = block.getName();
                        String string = block.getInput().toString();
                        if (string.length() == 0) {
                            string = block.getInitialInput();
                        }
                        Intrinsics.checkNotNullExpressionValue(string, "ifEmpty(...)");
                        toolCall = new Part.ToolCall(id, name, string, (String) null, 8, (DefaultConstructorMarker) null);
                    }
                    break;
                case -882361265:
                    if (type.equals("redacted_thinking")) {
                        String data = block.getData();
                        if (data.length() <= 0) {
                            data = null;
                        }
                        toolCall = data != null ? new Part.Thinking("", SignedThinking.INSTANCE.redacted(this.endpoint, data)) : null;
                    }
                    break;
                case 3556653:
                    if (type.equals("text")) {
                        String string2 = block.getText().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        if (string2.length() <= 0) {
                            string2 = null;
                        }
                        toolCall = string2 != null ? new Part.Text(string2) : null;
                    }
                    break;
                case 1224578480:
                    if (type.equals("thinking")) {
                        String string3 = block.getText().toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        String string4 = block.getSignature().toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        if (string4.length() <= 0) {
                            string4 = null;
                        }
                        toolCall = (string3.length() > 0 || string4 != null) ? new Part.Thinking(string3, string4 != null ? SignedThinking.INSTANCE.signed(this.endpoint, string4) : null) : null;
                    }
                    break;
            }
            if (toolCall != null) {
                arrayList.add(toolCall);
            }
        }
        ArrayList arrayList2 = arrayList;
        String str = this.reason;
        if (str != null) {
            switch (str) {
                case "tool_use":
                    stopReason = StopReason.ToolUse;
                    break;
                case "max_tokens":
                    stopReason = StopReason.MaxTokens;
                    break;
                case "stop_sequence":
                case "end_turn":
                    stopReason = StopReason.EndTurn;
                    break;
                default:
                    stopReason = StopReason.Other;
                    break;
            }
        } else {
            stopReason = StopReason.Other;
        }
        return new ModelReply(arrayList2, stopReason, this.usageOf.invoke(this.usage));
    }
}
