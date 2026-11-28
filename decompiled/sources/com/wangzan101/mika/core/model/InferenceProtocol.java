package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: InferenceRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/model/InferenceProtocol;", "", "provider", "", "instruction", "messages", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProvider", "()Ljava/lang/String;", "getInstruction", "getMessages", "Chat", "Responses", "Anthropic", "Gemini", "usageIn", "Lcom/wangzan101/mika/core/model/ReportedTokens;", "packet", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum InferenceProtocol {
    Chat("openai_compatible", null, "messages"),
    Responses("openai_compatible", "instructions", "input"),
    Anthropic("anthropic", "system", "messages"),
    Gemini("gcp.gemini", "systemInstruction", "contents");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String instruction;
    private final String messages;
    private final String provider;

    /* JADX INFO: compiled from: InferenceRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InferenceProtocol.values().length];
            try {
                iArr[InferenceProtocol.Responses.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InferenceProtocol.Anthropic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InferenceProtocol.Gemini.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InferenceProtocol.Chat.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<InferenceProtocol> getEntries() {
        return $ENTRIES;
    }

    InferenceProtocol(String str, String str2, String str3) {
        this.provider = str;
        this.instruction = str2;
        this.messages = str3;
    }

    public final String getInstruction() {
        return this.instruction;
    }

    public final String getMessages() {
        return this.messages;
    }

    public final String getProvider() {
        return this.provider;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a A[PHI: r0
  0x006a: PHI (r0v10 kotlinx.serialization.json.JsonElement) = (r0v8 kotlinx.serialization.json.JsonElement), (r0v25 kotlinx.serialization.json.JsonElement) binds: [B:25:0x0067, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    public final ReportedTokens usageIn(JsonObject packet) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(packet, "packet");
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        Integer numValueOf = null;
        if (i == 1) {
            Object obj = packet.get("response");
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject == null || (jsonElement2 = (JsonElement) jsonObject.get((Object) "usage")) == null) {
                jsonElement = (JsonElement) packet.get("usage");
            } else {
                jsonElement = jsonElement2;
            }
        } else if (i == 2) {
            Object obj2 = packet.get("message");
            JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            if (jsonObject2 == null || (jsonElement2 = (JsonElement) jsonObject2.get((Object) "usage")) == null) {
                jsonElement = (JsonElement) packet.get("usage");
            } else {
                jsonElement = jsonElement2;
            }
        } else if (i == 3) {
            jsonElement = (JsonElement) packet.get("usageMetadata");
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            jsonElement = (JsonElement) packet.get("usage");
        }
        JsonObject jsonObject3 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject3 == null) {
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return new ReportedTokens(usageIn$n(jsonObject3, "input_tokens"), usageIn$n(jsonObject3, "output_tokens"), usageIn$detail(jsonObject3, "input_tokens_details", "cached_tokens"));
        }
        if (i2 == 2) {
            Integer numUsageIn$n = usageIn$n(jsonObject3, "cache_read_input_tokens");
            Integer numUsageIn$n2 = usageIn$n(jsonObject3, "input_tokens");
            if (numUsageIn$n2 != null) {
                int iIntValue = numUsageIn$n2.intValue();
                int iIntValue2 = numUsageIn$n != null ? numUsageIn$n.intValue() : 0;
                Integer numUsageIn$n3 = usageIn$n(jsonObject3, "cache_creation_input_tokens");
                numValueOf = Integer.valueOf(iIntValue + iIntValue2 + (numUsageIn$n3 != null ? numUsageIn$n3.intValue() : 0));
            }
            return new ReportedTokens(numValueOf, usageIn$n(jsonObject3, "output_tokens"), numUsageIn$n);
        }
        if (i2 == 3) {
            Integer numUsageIn$n4 = usageIn$n(jsonObject3, "candidatesTokenCount");
            Integer numUsageIn$n5 = usageIn$n(jsonObject3, "thoughtsTokenCount");
            Integer numUsageIn$n6 = usageIn$n(jsonObject3, "promptTokenCount");
            if (numUsageIn$n4 != null || numUsageIn$n5 != null) {
                numValueOf = Integer.valueOf((numUsageIn$n4 != null ? numUsageIn$n4.intValue() : 0) + (numUsageIn$n5 != null ? numUsageIn$n5.intValue() : 0));
            }
            return new ReportedTokens(numUsageIn$n6, numValueOf, usageIn$n(jsonObject3, "cachedContentTokenCount"));
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Integer numUsageIn$n7 = usageIn$n(jsonObject3, "prompt_cache_hit_tokens");
        Integer numUsageIn$n8 = usageIn$n(jsonObject3, "prompt_cache_miss_tokens");
        Integer numUsageIn$n9 = usageIn$n(jsonObject3, "prompt_tokens");
        if (numUsageIn$n9 != null) {
            numValueOf = numUsageIn$n9;
        } else if (numUsageIn$n7 != null && numUsageIn$n8 != null) {
            numValueOf = Integer.valueOf(numUsageIn$n7.intValue() + numUsageIn$n8.intValue());
        }
        return new ReportedTokens(numValueOf, usageIn$n(jsonObject3, "completion_tokens"), (Integer) CollectionsKt.maxOrNull((Iterable) CollectionsKt.listOfNotNull((Object[]) new Integer[]{numUsageIn$n7, usageIn$detail(jsonObject3, "prompt_tokens_details", "cached_tokens")})));
    }

    private static final Integer usageIn$n(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    private static final Integer usageIn$detail(JsonObject jsonObject, String str, String str2) {
        Object obj = jsonObject.get((Object) str);
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) str2) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }
}
