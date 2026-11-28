package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.wangzan101.mika.core.model.ReasoningVia, still in use, count: 1, list:
  (r0v0 com.wangzan101.mika.core.model.ReasoningVia) from 0x003a: FILLED_NEW_ARRAY (r0v0 com.wangzan101.mika.core.model.ReasoningVia), (r1v1 com.wangzan101.mika.core.model.ReasoningVia) A[WRAPPED] (LINE:441) elemType: com.wangzan101.mika.core.model.ReasoningVia
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/model/ReasoningVia;", "", "wire", "", "field", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getWire", "()Ljava/lang/String;", "getField", "ReasoningContent", "Reasoning", "ThinkingChunks", "tag", "endpoint", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReasoningVia {
    ReasoningContent("reasoning_content", "reasoning_content"),
    Reasoning("reasoning", "reasoning"),
    ThinkingChunks("thinking_chunks", null);

    private final String field;
    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<ReasoningVia> fields = CollectionsKt.listOf((Object[]) new ReasoningVia[]{new ReasoningVia("reasoning_content", "reasoning_content"), new ReasoningVia("reasoning", "reasoning")});

    public static EnumEntries<ReasoningVia> getEntries() {
        return $ENTRIES;
    }

    private ReasoningVia(String str, String str2) {
        super(str, i);
        this.wire = str;
        this.field = str2;
    }

    public final String getField() {
        return this.field;
    }

    public final String getWire() {
        return this.wire;
    }

    static {
    }

    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/model/ReasoningVia$Companion;", "", "<init>", "()V", "fields", "", "Lcom/wangzan101/mika/core/model/ReasoningVia;", "getFields", "()Ljava/util/List;", "ofField", "name", "", "of", "opaque", "endpoint", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<ReasoningVia> getFields() {
            return ReasoningVia.fields;
        }

        public final ReasoningVia ofField(String name) {
            Object next;
            Iterator<T> it = getFields().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ReasoningVia) next).getField(), name)) {
                    return (ReasoningVia) next;
                }
            }
            next = null;
            return (ReasoningVia) next;
        }

        public final ReasoningVia of(String opaque, String endpoint) {
            Object objM9749constructorimpl;
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            ReasoningVia reasoningVia = null;
            if (opaque == null) {
                return null;
            }
            Companion companion = ReasoningVia.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(opaque);
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
            if (jsonObject == null) {
                return null;
            }
            Object obj = jsonObject.get((Object) "endpoint");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, endpoint)) {
                return null;
            }
            Object obj2 = jsonObject.get((Object) "via");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
            for (ReasoningVia reasoningVia2 : ReasoningVia.getEntries()) {
                if (Intrinsics.areEqual(reasoningVia2.getWire(), contentOrNull)) {
                    reasoningVia = reasoningVia2;
                    break;
                }
            }
            return reasoningVia;
        }
    }

    public static ReasoningVia valueOf(String str) {
        return (ReasoningVia) Enum.valueOf(ReasoningVia.class, str);
    }

    public static ReasoningVia[] values() {
        return (ReasoningVia[]) $VALUES.clone();
    }

    public final String tag(String endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "endpoint", endpoint);
        JsonElementBuildersKt.put(jsonObjectBuilder, "via", this.wire);
        return jsonObjectBuilder.build().toString();
    }
}
