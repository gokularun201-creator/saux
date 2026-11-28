package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: DoubaoProtocol.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J \u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0010H\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/voice/DoubaoProtocol;", "", "<init>", "()V", "ENDPOINT", "", "DURATION", "CONCURRENT", "resources", "", "getResources", "()Ljava/util/Set;", "CHUNK_SAMPLES", "", "MAX_PAYLOAD", "initial", "", AudioCapabilityKt.AUDIO, "pcm", "", "last", "", "packet", "typeAndFlags", "serialization", "payload", "response", "Lcom/wangzan101/mika/voice/DoubaoProtocol$Response;", "bytes", "Response", "ServiceError", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubaoProtocol {
    public static final int CHUNK_SAMPLES = 3200;
    public static final String ENDPOINT = "wss://openspeech.bytedance.com/api/v3/sauc/bigmodel_async";
    private static final int MAX_PAYLOAD = 1048576;
    public static final DoubaoProtocol INSTANCE = new DoubaoProtocol();
    public static final String DURATION = "volc.seedasr.sauc.duration";
    public static final String CONCURRENT = "volc.seedasr.sauc.concurrent";
    private static final Set<String> resources = SetsKt.setOf((Object[]) new String[]{DURATION, CONCURRENT});
    public static final int $stable = 8;

    private DoubaoProtocol() {
    }

    public final Set<String> getResources() {
        return resources;
    }

    /* JADX INFO: compiled from: DoubaoProtocol.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/DoubaoProtocol$Response;", "", "text", "", "last", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getLast", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Response {
        public static final int $stable = 0;
        private final boolean last;
        private final String text;

        public static /* synthetic */ Response copy$default(Response response, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = response.text;
            }
            if ((i & 2) != 0) {
                z = response.last;
            }
            return response.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getLast() {
            return this.last;
        }

        public final Response copy(String text, boolean last) {
            return new Response(text, last);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Response)) {
                return false;
            }
            Response response = (Response) other;
            return Intrinsics.areEqual(this.text, response.text) && this.last == response.last;
        }

        public int hashCode() {
            String str = this.text;
            return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.last);
        }

        public String toString() {
            return "Response(text=" + this.text + ", last=" + this.last + ")";
        }

        public Response(String str, boolean z) {
            this.text = str;
            this.last = z;
        }

        public final boolean getLast() {
            return this.last;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: DoubaoProtocol.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voice/DoubaoProtocol$ServiceError;", "Ljava/io/IOException;", "code", "", "<init>", "(J)V", "getCode", "()J", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ServiceError extends IOException {
        public static final int $stable = 8;
        private final long code;

        public ServiceError(long j) {
            super("Doubao ASR code " + j);
            this.code = j;
        }

        public final long getCode() {
            return this.code;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initial$lambda$2$lambda$0(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "format", "pcm");
        JsonElementBuildersKt.put(putJsonObject, "codec", "raw");
        JsonElementBuildersKt.put(putJsonObject, "rate", (Number) 16000);
        JsonElementBuildersKt.put(putJsonObject, "bits", (Number) 16);
        JsonElementBuildersKt.put(putJsonObject, "channel", (Number) 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initial$lambda$2$lambda$1(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "model_name", "bigmodel");
        JsonElementBuildersKt.put(putJsonObject, "result_type", "full");
        JsonElementBuildersKt.put(putJsonObject, "enable_itn", (Boolean) true);
        JsonElementBuildersKt.put(putJsonObject, "enable_punc", (Boolean) true);
        return Unit.INSTANCE;
    }

    public final byte[] audio(short[] pcm, boolean last) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(pcm.length * 2).order(ByteOrder.LITTLE_ENDIAN);
        for (short s : pcm) {
            byteBufferOrder.putShort(s);
        }
        int i = last ? 34 : 32;
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return packet(i, 0, bArrArray);
    }

    private final byte[] packet(int typeAndFlags, int serialization, byte[] payload) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(payload);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(gZIPOutputStream, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] bArrArray = ByteBuffer.allocate(byteArray.length + 8).order(ByteOrder.BIG_ENDIAN).put((byte) 17).put((byte) typeAndFlags).put((byte) ((serialization << 4) | 1)).put((byte) 0).putInt(byteArray.length).put(byteArray).array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            return bArrArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(gZIPOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c1  */
    public final Response response(byte[] bytes) throws IOException {
        int i;
        int i2;
        Long lValueOf;
        boolean z;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int length = bytes.length;
        if (8 > length || length >= 1048577) {
            throw new IllegalArgumentException("Invalid ASR packet length".toString());
        }
        byte b = bytes[0];
        int i3 = (b & 15) * 4;
        if ((b >>> 4) != 1 || i3 < 4 || i3 > bytes.length - 4) {
            throw new IllegalArgumentException("Invalid ASR header".toString());
        }
        byte b2 = bytes[1];
        int i4 = (b2 & UByte.MAX_VALUE) >>> 4;
        int i5 = b2 & 15;
        byte b3 = bytes[2];
        int i6 = (b3 & UByte.MAX_VALUE) >>> 4;
        int i7 = b3 & 15;
        if (i4 != 9 && i4 != 15) {
            throw new IllegalArgumentException("Unexpected ASR message type".toString());
        }
        if (i5 < 0 || i5 >= 4 || i7 < 0 || i7 >= 2) {
            throw new IllegalArgumentException("Unsupported ASR packet".toString());
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bytes).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.position(i3);
        String strJoinToString$default = null;
        if (i4 == 15) {
            if (byteBufferOrder.remaining() < 8) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            lValueOf = Long.valueOf(((long) byteBufferOrder.getInt()) & 4294967295L);
            i2 = 0;
        } else {
            if (i6 != 1) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if ((b2 & 1) == 0) {
                i = 0;
            } else {
                if (byteBufferOrder.remaining() < 8) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                i = byteBufferOrder.getInt();
            }
            i2 = i;
            lValueOf = null;
        }
        if (byteBufferOrder.remaining() < 4) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i8 = byteBufferOrder.getInt();
        if (i8 < 0 || i8 != byteBufferOrder.remaining()) {
            throw new IllegalArgumentException("Invalid ASR payload length".toString());
        }
        if (lValueOf != null) {
            throw new ServiceError(lValueOf.longValue());
        }
        byte[] bArr = new byte[i8];
        byteBufferOrder.get(bArr);
        if (i7 == 1) {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            try {
                GZIPInputStream gZIPInputStream2 = gZIPInputStream;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int i9 = gZIPInputStream2.read(bArr2);
                    if (i9 >= 0) {
                        if (byteArrayOutputStream.size() + i9 > 1048576) {
                            throw new IllegalArgumentException("ASR payload too large".toString());
                        }
                        byteArrayOutputStream.write(bArr2, 0, i9);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(gZIPInputStream, null);
                        bArr = byteArray;
                        break;
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gZIPInputStream, th);
                    throw th2;
                }
            }
        }
        Json.Companion companion = Json.INSTANCE;
        Intrinsics.checkNotNull(bArr);
        JsonObject jsonObject = JsonElementKt.getJsonObject(companion.parseToJsonElement(new String(bArr, Charsets.UTF_8)));
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "code");
        if (jsonElement != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive3)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue != 0 && jLongValue != 20000000) {
                throw new ServiceError(jLongValue);
            }
        }
        Object obj = jsonObject.get((Object) "payload_msg");
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 == null) {
            jsonObject2 = jsonObject;
        }
        Object obj2 = (JsonElement) jsonObject2.get((Object) "result");
        if (obj2 instanceof JsonObject) {
            JsonElement jsonElement2 = (JsonElement) ((JsonObject) obj2).get((Object) "text");
            if (jsonElement2 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null) {
                strJoinToString$default = JsonElementKt.getContentOrNull(jsonPrimitive2);
            }
        } else if (obj2 instanceof JsonArray) {
            strJoinToString$default = CollectionsKt.joinToString$default((Iterable) obj2, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.voice.DoubaoProtocol$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return DoubaoProtocol.response$lambda$14((JsonElement) obj3);
                }
            }, 30, null);
        }
        if ((b2 & 2) == 0 && i2 >= 0) {
            JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "is_last_package");
            z = (jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? false : Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) true);
        }
        return new Response(strJoinToString$default, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence response$lambda$14(JsonElement it) {
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(it, "it");
        JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(it).get((Object) "text");
        String contentOrNull = (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive);
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        return contentOrNull;
    }

    public final byte[] initial() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, AudioCapabilityKt.AUDIO, new Function1() { // from class: com.wangzan101.mika.voice.DoubaoProtocol$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DoubaoProtocol.initial$lambda$2$lambda$0((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "request", new Function1() { // from class: com.wangzan101.mika.voice.DoubaoProtocol$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DoubaoProtocol.initial$lambda$2$lambda$1((JsonObjectBuilder) obj);
            }
        });
        Unit unit = Unit.INSTANCE;
        byte[] bytes = jsonObjectBuilder.build().toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return packet(16, 1, bytes);
    }
}
