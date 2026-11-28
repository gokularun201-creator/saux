package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.Collection;
import java.util.List;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001'BM\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0004J\u0018\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u000bH\u0002J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0004H\u0002J\u0006\u0010%\u001a\u00020&R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/model/OpenAiStream;", "", "onText", "Lkotlin/Function1;", "", "", "usageOf", "Lkotlinx/serialization/json/JsonElement;", "Lcom/wangzan101/mika/core/model/Usage;", "thinkingOf", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/model/ReasoningVia;", "Lcom/wangzan101/mika/core/model/Part$Thinking;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "json", "Lkotlinx/serialization/json/Json;", "visible", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "thinking", "thinkingVia", "calls", "Ljava/util/SortedMap;", "", "Lcom/wangzan101/mika/core/model/OpenAiStream$Call;", "usage", HelperHandoff.KEY_REASON, "done", "", "chunks", "accept", McpCategory.DATA, "appendThinking", "t", "via", "appendVisible", RunFacts.LEGACY_FINISH, "Lcom/wangzan101/mika/core/model/ModelReply;", "Call", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class OpenAiStream {
    private final SortedMap<Integer, Call> calls;
    private int chunks;
    private boolean done;
    private final Json json;
    private final Function1<String, Unit> onText;
    private String reason;
    private final StringBuilder thinking;
    private final Function2<String, ReasoningVia, Part.Thinking> thinkingOf;
    private ReasoningVia thinkingVia;
    private Usage usage;
    private final Function1<JsonElement, Usage> usageOf;
    private final StringBuilder visible;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenAiStream(Function1<? super String, Unit> onText, Function1<? super JsonElement, Usage> usageOf, Function2<? super String, ? super ReasoningVia, Part.Thinking> thinkingOf) {
        Intrinsics.checkNotNullParameter(onText, "onText");
        Intrinsics.checkNotNullParameter(usageOf, "usageOf");
        Intrinsics.checkNotNullParameter(thinkingOf, "thinkingOf");
        this.onText = onText;
        this.usageOf = usageOf;
        this.thinkingOf = thinkingOf;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiStream$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiStream.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.visible = new StringBuilder();
        this.thinking = new StringBuilder();
        this.calls = MapsKt.sortedMapOf(new Pair[0]);
    }

    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\f\b\u0002\u0010\u0006\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u0010\u000e\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u0010\u000f\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J3\u0010\u0010\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\f\b\u0002\u0010\u0006\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0006\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/model/OpenAiStream$Call;", "", "id", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "name", "args", "<init>", "(Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;)V", "getId", "()Ljava/lang/StringBuilder;", "getName", "getArgs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Call {
        private final StringBuilder args;
        private final StringBuilder id;
        private final StringBuilder name;

        public Call() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Call copy$default(Call call, StringBuilder sb, StringBuilder sb2, StringBuilder sb3, int i, Object obj) {
            if ((i & 1) != 0) {
                sb = call.id;
            }
            if ((i & 2) != 0) {
                sb2 = call.name;
            }
            if ((i & 4) != 0) {
                sb3 = call.args;
            }
            return call.copy(sb, sb2, sb3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StringBuilder getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StringBuilder getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final StringBuilder getArgs() {
            return this.args;
        }

        public final Call copy(StringBuilder id, StringBuilder name, StringBuilder args) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            return new Call(id, name, args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Call)) {
                return false;
            }
            Call call = (Call) other;
            return Intrinsics.areEqual(this.id, call.id) && Intrinsics.areEqual(this.name, call.name) && Intrinsics.areEqual(this.args, call.args);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.args.hashCode();
        }

        public String toString() {
            return "Call(id=" + ((Object) this.id) + ", name=" + ((Object) this.name) + ", args=" + ((Object) this.args) + ")";
        }

        public Call(StringBuilder id, StringBuilder name, StringBuilder args) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(args, "args");
            this.id = id;
            this.name = name;
            this.args = args;
        }

        public /* synthetic */ Call(StringBuilder sb, StringBuilder sb2, StringBuilder sb3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new StringBuilder() : sb, (i & 2) != 0 ? new StringBuilder() : sb2, (i & 4) != 0 ? new StringBuilder() : sb3);
        }

        public final StringBuilder getId() {
            return this.id;
        }

        public final StringBuilder getName() {
            return this.name;
        }

        public final StringBuilder getArgs() {
            return this.args;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final boolean accept(String data) throws ModelError {
        String contentOrNull;
        Integer intOrNull;
        String contentOrNull2;
        String contentOrNull3;
        String contentOrNull4;
        String contentOrNull5;
        String contentOrNull6;
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(data, OpenAiCompatModel.STREAM_DONE)) {
            this.done = true;
            return true;
        }
        try {
            JsonObject jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(data));
            ModelError modelErrorStreamError = ModelHttp.INSTANCE.streamError(jsonObject);
            if (modelErrorStreamError != null) {
                throw modelErrorStreamError;
            }
            this.chunks++;
            Usage usageInvoke = this.usageOf.invoke((JsonElement) jsonObject.get((Object) "usage"));
            if (usageInvoke != null) {
                this.usage = usageInvoke;
            }
            Object obj = jsonObject.get((Object) "choices");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            JsonElement jsonElement = jsonArray != null ? (JsonElement) CollectionsKt.firstOrNull((List) jsonArray) : null;
            JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject2 == null) {
                return false;
            }
            Object obj2 = jsonObject2.get((Object) "finish_reason");
            JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive != null && (contentOrNull6 = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                if (contentOrNull6.length() <= 0) {
                    contentOrNull6 = null;
                }
                if (contentOrNull6 != null) {
                    this.reason = contentOrNull6;
                }
            }
            Object obj3 = jsonObject2.get((Object) "delta");
            JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
            if (jsonObject3 == null) {
                return false;
            }
            for (ReasoningVia reasoningVia : ReasoningVia.INSTANCE.getFields()) {
                String field = reasoningVia.getField();
                Intrinsics.checkNotNull(field);
                Object obj4 = jsonObject3.get((Object) field);
                JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                if (jsonPrimitive2 != null && (contentOrNull5 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                    appendThinking(contentOrNull5, reasoningVia);
                }
            }
            JsonElement jsonElement2 = (JsonElement) jsonObject3.get((Object) "content");
            if (jsonElement2 instanceof JsonArray) {
                ContentChunks contentChunksOf = ContentChunks.INSTANCE.of((JsonArray) jsonElement2);
                if (contentChunksOf.getThinking().length() > 0) {
                    appendThinking(contentChunksOf.getThinking(), ReasoningVia.ThinkingChunks);
                }
                appendVisible(contentChunksOf.getText());
            } else if ((jsonElement2 instanceof JsonPrimitive) && (contentOrNull = JsonElementKt.getContentOrNull((JsonPrimitive) jsonElement2)) != null) {
                appendVisible(contentOrNull);
            }
            Object obj5 = jsonObject3.get((Object) "tool_calls");
            JsonArray jsonArray2 = obj5 instanceof JsonArray ? (JsonArray) obj5 : null;
            if (jsonArray2 != null) {
                for (JsonElement jsonElement3 : jsonArray2) {
                    JsonObject jsonObject4 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
                    if (jsonObject4 != null) {
                        Object obj6 = jsonObject4.get((Object) "index");
                        JsonPrimitive jsonPrimitive3 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                        if (jsonPrimitive3 != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive3)) != null) {
                            int iIntValue = intOrNull.intValue();
                            SortedMap<Integer, Call> sortedMap = this.calls;
                            Integer numValueOf = Integer.valueOf(iIntValue);
                            Call call = sortedMap.get(numValueOf);
                            if (call == null) {
                                call = new Call(null, null, null, 7, null);
                                sortedMap.put(numValueOf, call);
                            }
                            Call call2 = call;
                            Object obj7 = jsonObject4.get((Object) "id");
                            JsonPrimitive jsonPrimitive4 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                            if (jsonPrimitive4 != null && (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive4)) != null) {
                                call2.getId().append(contentOrNull4);
                            }
                            Object obj8 = jsonObject4.get((Object) "function");
                            JsonObject jsonObject5 = obj8 instanceof JsonObject ? (JsonObject) obj8 : null;
                            JsonElement jsonElement4 = jsonObject5 != null ? (JsonElement) jsonObject5.get((Object) "name") : null;
                            JsonPrimitive jsonPrimitive5 = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
                            if (jsonPrimitive5 != null && (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive5)) != null) {
                                call2.getName().append(contentOrNull3);
                            }
                            JsonElement jsonElement5 = jsonObject5 != null ? (JsonElement) jsonObject5.get((Object) "arguments") : null;
                            JsonPrimitive jsonPrimitive6 = jsonElement5 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement5 : null;
                            if (jsonPrimitive6 != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive6)) != null) {
                                call2.getArgs().append(contentOrNull2);
                            }
                        }
                    }
                }
            }
            return this.done;
        } catch (Exception e) {
            throw new ModelError.BadResponse("流式响应不是合法 JSON", e);
        }
    }

    private final void appendThinking(String t, ReasoningVia via) {
        if (t.length() == 0) {
            return;
        }
        if (this.thinkingVia == null) {
            this.thinkingVia = via;
        }
        if (via == this.thinkingVia) {
            this.thinking.append(t);
        }
    }

    private final void appendVisible(String t) {
        if (t.length() == 0) {
            return;
        }
        this.visible.append(t);
        Function1<String, Unit> function1 = this.onText;
        LeakedToolMarkup leakedToolMarkup = LeakedToolMarkup.INSTANCE;
        String string = this.visible.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        function1.invoke(leakedToolMarkup.stripMarkup(string));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x011f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ModelReply finish() throws ModelError.StreamCut, ModelError.BadResponse {
        StopReason stopReason;
        if (!this.done && this.reason == null) {
            throw new ModelError.StreamCut();
        }
        if (this.chunks == 0) {
            throw new ModelError.BadResponse("流式响应没有内容", null, 2, null);
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        ReasoningVia reasoningVia = this.thinkingVia;
        if (reasoningVia != null) {
            if (this.thinking.length() <= 0) {
                reasoningVia = null;
            }
            if (reasoningVia != null) {
                Function2<String, ReasoningVia, Part.Thinking> function2 = this.thinkingOf;
                String string = this.thinking.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                listCreateListBuilder.add(function2.invoke(string, reasoningVia));
            }
        }
        if (this.visible.length() > 0) {
            String string2 = this.visible.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            listCreateListBuilder.add(new Part.Text(string2));
        }
        Collection<Call> collectionValues = this.calls.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (Call call : collectionValues) {
            if (call.getName().length() == 0 || call.getId().length() == 0) {
                throw new ModelError.BadResponse("工具调用流缺少名称或编号", null, 2, null);
            }
            String string3 = call.getId().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            String string4 = call.getName().toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            String string5 = call.getArgs().toString();
            if (string5.length() == 0) {
                string5 = "{}";
            }
            Intrinsics.checkNotNullExpressionValue(string5, "ifEmpty(...)");
            listCreateListBuilder.add(new Part.ToolCall(string3, string4, string5, (String) null, 8, (DefaultConstructorMarker) null));
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        String str = this.reason;
        if (str != null) {
            switch (str.hashCode()) {
                case -1106363674:
                    if (str.equals("length")) {
                        stopReason = StopReason.MaxTokens;
                    } else if (this.calls.isEmpty()) {
                        stopReason = StopReason.Other;
                    } else {
                        stopReason = StopReason.ToolUse;
                    }
                    break;
                case -25949074:
                    if (str.equals("tool_calls")) {
                        stopReason = StopReason.ToolUse;
                    } else if (this.calls.isEmpty()) {
                        stopReason = StopReason.ToolUse;
                    } else {
                        stopReason = StopReason.Other;
                    }
                    break;
                case 3540994:
                    if (str.equals("stop")) {
                        stopReason = StopReason.EndTurn;
                    } else if (this.calls.isEmpty()) {
                        stopReason = StopReason.ToolUse;
                    } else {
                        stopReason = StopReason.Other;
                    }
                    break;
                case 2053138021:
                    if (str.equals("function_call")) {
                        stopReason = StopReason.ToolUse;
                    } else if (this.calls.isEmpty()) {
                        stopReason = StopReason.ToolUse;
                    } else {
                        stopReason = StopReason.Other;
                    }
                    break;
                default:
                    if (this.calls.isEmpty()) {
                        stopReason = StopReason.ToolUse;
                    } else {
                        stopReason = StopReason.Other;
                    }
                    break;
            }
        } else if (this.calls.isEmpty()) {
            stopReason = StopReason.ToolUse;
        } else {
            stopReason = StopReason.Other;
        }
        return LeakedToolMarkup.INSTANCE.repair(new ModelReply(listBuild, stopReason, this.usage));
    }
}
