package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/model/ContentChunks;", "", "text", "", "thinking", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getThinking", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ContentChunks {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String text;
    private final String thinking;

    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ContentChunks$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/core/model/ContentChunks;", "content", "Lkotlinx/serialization/json/JsonArray;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ContentChunks of(JsonArray content) {
            String contentOrNull;
            String contentOrNull2;
            String contentOrNull3;
            Intrinsics.checkNotNullParameter(content, "content");
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (JsonElement jsonElement : content) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null) {
                    Object obj = jsonObject.get((Object) "type");
                    JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    String contentOrNull4 = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                    if (Intrinsics.areEqual(contentOrNull4, "text")) {
                        Object obj2 = jsonObject.get((Object) "text");
                        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        if (jsonPrimitive2 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                            sb.append(contentOrNull);
                        }
                    } else if (Intrinsics.areEqual(contentOrNull4, "thinking")) {
                        Object obj3 = (JsonElement) jsonObject.get((Object) "thinking");
                        if (!(obj3 instanceof JsonArray)) {
                            if ((obj3 instanceof JsonPrimitive) && (contentOrNull3 = JsonElementKt.getContentOrNull((JsonPrimitive) obj3)) != null) {
                                sb2.append(contentOrNull3);
                            }
                        } else {
                            for (JsonElement jsonElement2 : (Iterable) obj3) {
                                JsonObject jsonObject2 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                                JsonElement jsonElement3 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "text") : null;
                                JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                                if (jsonPrimitive3 != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null) {
                                    sb2.append(contentOrNull2);
                                }
                            }
                        }
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new ContentChunks(string, string2);
        }
    }

    public ContentChunks(String text, String thinking) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(thinking, "thinking");
        this.text = text;
        this.thinking = thinking;
    }

    public final String getText() {
        return this.text;
    }

    public final String getThinking() {
        return this.thinking;
    }
}
