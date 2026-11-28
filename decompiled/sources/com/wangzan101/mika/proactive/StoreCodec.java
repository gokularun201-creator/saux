package com.wangzan101.mika.proactive;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.KeyCipher;
import javax.crypto.AEADBadTagException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: StoreCodec.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e2\u0006\u0010\u000f\u001a\u0002H\f2\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J9\u0010\u0013\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u00172\u0006\u0010\u0018\u001a\u00020\u0011¢\u0006\u0002\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/proactive/StoreCodec;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "VERSION", "", "write", "", ExifInterface.GPS_DIRECTION_TRUE, "serializer", "Lkotlinx/serialization/SerializationStrategy;", McpCategory.DATA, StoreCodec.VERSION, "", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;I)[B", "read", "bytes", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "Lkotlinx/serialization/DeserializationStrategy;", "known", "([BLcom/wangzan101/mika/settings/KeyCipher;Lkotlinx/serialization/DeserializationStrategy;I)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StoreCodec {
    private static final String VERSION = "version";
    public static final StoreCodec INSTANCE = new StoreCodec();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.proactive.StoreCodec$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return StoreCodec.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    private StoreCodec() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final Json getJson() {
        return json;
    }

    public final <T> byte[] write(SerializationStrategy<? super T> serializer, T data, int version) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        JsonElement jsonElementEncodeToJsonElement = json.encodeToJsonElement(serializer, data);
        Intrinsics.checkNotNull(jsonElementEncodeToJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        byte[] bytes = new JsonObject(MapsKt.plus(MapsKt.mapOf(TuplesKt.to(VERSION, JsonElementKt.JsonPrimitive(Integer.valueOf(version)))), MapsKt.minus((JsonObject) jsonElementEncodeToJsonElement, VERSION))).toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final <T> T read(byte[] bytes, KeyCipher cipher, DeserializationStrategy<? extends T> serializer, int known) throws NewerStoreVersion {
        Integer intOrNull;
        int iIntValue;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        try {
            byte[] bArrDecrypt = cipher.decrypt(bytes);
            Json json2 = json;
            JsonElement toJsonElement = json2.parseToJsonElement(new String(bArrDecrypt, Charsets.UTF_8));
            JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            if (jsonObject == null) {
                throw new SerializationException("store is not an object");
            }
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) VERSION);
            if (jsonElement != null) {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                if (jsonPrimitive != null) {
                    JsonPrimitive jsonPrimitive2 = jsonPrimitive.getIsString() ? null : jsonPrimitive;
                    iIntValue = (jsonPrimitive2 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) ? 1 : intOrNull.intValue();
                }
                throw new SerializationException("store version is not a number");
            }
            if (iIntValue > known) {
                throw new NewerStoreVersion(iIntValue, known);
            }
            return (T) json2.decodeFromJsonElement(serializer, jsonObject);
        } catch (IllegalArgumentException | AEADBadTagException unused) {
            return null;
        }
    }
}
